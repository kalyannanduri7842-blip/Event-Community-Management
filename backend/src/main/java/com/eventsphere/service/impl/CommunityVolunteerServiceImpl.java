package com.eventsphere.service.impl;

import com.eventsphere.dto.EventSphereDtos.*;
import com.eventsphere.entity.CommunityMessagingEntities.*;
import com.eventsphere.entity.CoreIdentityEventEntities.*;
import com.eventsphere.entity.TicketingPaymentEntities.*;
import com.eventsphere.entity.VolunteerCertModerationEntities.*;
import com.eventsphere.enums.*;
import com.eventsphere.exception.EventSphereExceptions.*;
import com.eventsphere.repository.EventSphereRepositories.*;
import com.eventsphere.service.CommunityVolunteerService;
import com.eventsphere.util.AuditHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class CommunityVolunteerServiceImpl implements CommunityVolunteerService {
    private final CommunityRepo commRepo;
    private final CommunityMemberRepo memberRepo;
    private final CommunityPostRepo postRepo;
    private final PostReactionRepo reactRepo;
    private final MessageRepo msgRepo;
    private final VolunteerApplicationRepo volAppRepo;
    private final VolunteerAssignmentRepo volAssignRepo;
    private final VolunteerTaskRepo taskRepo;
    private final CertificateRepo certRepo;
    private final NotificationRepo notifRepo;
    private final AnnouncementRepo annRepo;
    private final EventReportRepo eventReportRepo;
    private final CommunityReportRepo commReportRepo;
    private final AuditLogRepo auditLogRepo;
    private final EventRepo eventRepo;
    private final BookingRepo bookingRepo;
    private final QrCheckinRepo checkinRepo;
    private final PaymentRepo paymentRepo;
    private final UserRepo userRepo;
    private final SimpMessagingTemplate messagingTemplate;
    private final AuditHelper auditHelper;

    private UserEntity currentUser() {
        return userRepo.findByEmail(auditHelper.currentUsername())
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CommunityDto> listCommunities() {
        return commRepo.findAll().stream().map(c -> {
            long cnt = memberRepo.findAll().stream().filter(m -> m.getCommunity().getId().equals(c.getId())).count();
            return new CommunityDto(c.getId(), c.getSlug(), c.getName(), c.getDescription(), c.getVisibility(), c.getAdminEmail(), (int) cnt);
        }).toList();
    }

    @Override
    public CommunityDto createCommunity(CommunityCreate req) {
        if (commRepo.existsBySlug(req.slug())) {
            throw new ConflictException("Community slug already exists: " + req.slug());
        }
        CommunityEntity saved = commRepo.save(CommunityEntity.builder()
            .slug(req.slug()).name(req.name()).description(req.description())
            .visibility(req.visibility() != null ? req.visibility() : "PUBLIC")
            .adminEmail(auditHelper.currentUsername()).build());
        memberRepo.save(CommunityMemberEntity.builder().community(saved).user(currentUser()).status("APPROVED").build());
        auditHelper.record("CREATE_COMMUNITY", "COMMUNITY", saved.getId().toString(), saved.getName());
        return new CommunityDto(saved.getId(), saved.getSlug(), saved.getName(), saved.getDescription(), saved.getVisibility(), saved.getAdminEmail(), 1);
    }

    @Override
    public void joinCommunity(Long communityId) {
        UserEntity u = currentUser();
        if (memberRepo.findByCommunityIdAndUserId(communityId, u.getId()).isPresent()) return;
        CommunityEntity c = commRepo.findById(communityId).orElseThrow(() -> new ResourceNotFoundException("Community not found"));
        String status = "PRIVATE".equalsIgnoreCase(c.getVisibility()) ? "PENDING" : "APPROVED";
        memberRepo.save(CommunityMemberEntity.builder().community(c).user(u).status(status).build());
    }

    @Override
    @Transactional(readOnly = true)
    public List<PostDto> listPosts(Long communityId) {
        List<CommunityPostEntity> list = communityId != null ? postRepo.findByCommunityIdOrderByCreatedAtDesc(communityId) : postRepo.findAll();
        return list.stream().map(p -> new PostDto(p.getId(), p.getCommunity().getId(), p.getCommunity().getName(), p.getAuthor().getFullName(), p.getTitle(), p.getContent(), p.getLikesCount(), p.getFlagged(), p.getCreatedAt())).toList();
    }

    @Override
    public PostDto createPost(Long communityId, PostCreate req) {
        CommunityEntity c = commRepo.findById(communityId).orElseThrow(() -> new ResourceNotFoundException("Community not found"));
        UserEntity u = currentUser();
        CommunityPostEntity saved = postRepo.save(CommunityPostEntity.builder()
            .community(c).author(u).title(req.title()).content(req.content()).build());
        return new PostDto(saved.getId(), c.getId(), c.getName(), u.getFullName(), saved.getTitle(), saved.getContent(), 0, false, saved.getCreatedAt());
    }

    @Override
    public void toggleLike(Long postId) {
        CommunityPostEntity post = postRepo.findById(postId).orElseThrow(() -> new ResourceNotFoundException("Post not found"));
        UserEntity u = currentUser();
        Optional<PostReactionEntity> existing = reactRepo.findByPostIdAndUserId(postId, u.getId());
        if (existing.isPresent()) {
            reactRepo.delete(existing.get());
            post.setLikesCount(Math.max(0, post.getLikesCount() - 1));
        } else {
            reactRepo.save(PostReactionEntity.builder().post(post).user(u).reactionType("LIKE").build());
            post.setLikesCount(post.getLikesCount() + 1);
        }
        postRepo.save(post);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MessageDto> listMessages(String channelType, Long channelId) {
        return msgRepo.findByChannelTypeAndChannelIdOrderBySentAtAsc(channelType, channelId).stream()
            .map(m -> new MessageDto(m.getId(), m.getChannelType(), m.getChannelId(), m.getSenderName(), m.getSenderEmail(), m.getBody(), m.getSentAt())).toList();
    }

    @Override
    public MessageDto sendMessage(MessageCreate req) {
        UserEntity u = currentUser();
        MessageEntity saved = msgRepo.save(MessageEntity.builder()
            .channelType(req.channelType()).channelId(req.channelId())
            .senderName(u.getFullName()).senderEmail(u.getEmail()).body(req.body()).build());
        MessageDto dto = new MessageDto(saved.getId(), saved.getChannelType(), saved.getChannelId(), saved.getSenderName(), saved.getSenderEmail(), saved.getBody(), saved.getSentAt());
        messagingTemplate.convertAndSend("/topic/messages", dto);
        return dto;
    }

    @Override
    @Transactional(readOnly = true)
    public List<VolunteerAppDto> listVolunteerApplications(Long eventId) {
        List<VolunteerApplicationEntity> list = eventId != null ? volAppRepo.findByEventId(eventId) : volAppRepo.findAll();
        return list.stream().map(a -> new VolunteerAppDto(a.getId(), a.getEvent().getId(), a.getEvent().getTitle(), a.getUser().getId(), a.getUser().getFullName(), a.getSkills(), a.getStatus(), a.getAppliedAt())).toList();
    }

    @Override
    public VolunteerAppDto applyVolunteer(VolunteerApplyRequest req) {
        EventEntity e = eventRepo.findById(req.eventId()).orElseThrow(() -> new ResourceNotFoundException("Event not found"));
        UserEntity u = currentUser();
        VolunteerApplicationEntity saved = volAppRepo.save(VolunteerApplicationEntity.builder().event(e).user(u).skills(req.skills()).status("PENDING").build());
        return new VolunteerAppDto(saved.getId(), e.getId(), e.getTitle(), u.getId(), u.getFullName(), saved.getSkills(), saved.getStatus(), saved.getAppliedAt());
    }

    @Override
    public VolunteerAppDto approveVolunteer(Long applicationId, String status) {
        VolunteerApplicationEntity a = volAppRepo.findById(applicationId).orElseThrow(() -> new ResourceNotFoundException("Application not found"));
        a.setStatus(status);
        VolunteerApplicationEntity saved = volAppRepo.save(a);
        if ("APPROVED".equalsIgnoreCase(status)) {
            notifRepo.save(NotificationEntity.builder().user(a.getUser()).title("Volunteer Approved").message("You are confirmed as a volunteer for " + a.getEvent().getTitle()).category("VOLUNTEER").build());
        }
        return new VolunteerAppDto(saved.getId(), saved.getEvent().getId(), saved.getEvent().getTitle(), saved.getUser().getId(), saved.getUser().getFullName(), saved.getSkills(), saved.getStatus(), saved.getAppliedAt());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VolunteerTaskDto> listVolunteerTasks() {
        return taskRepo.findAll().stream().map(t -> new VolunteerTaskDto(t.getId(), t.getEvent().getId(), t.getEvent().getTitle(), t.getAssignee().getId(), t.getAssignee().getFullName(), t.getTitle(), t.getStatus())).toList();
    }

    @Override
    public VolunteerTaskDto createVolunteerTask(VolunteerTaskCreate req) {
        EventEntity e = eventRepo.findById(req.eventId()).orElseThrow(() -> new ResourceNotFoundException("Event not found"));
        UserEntity assignee = userRepo.findById(req.assigneeUserId()).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        volAssignRepo.save(VolunteerAssignmentEntity.builder().event(e).user(assignee).teamName(req.teamName() != null ? req.teamName() : "Operations Crew").responsibility(req.responsibility() != null ? req.responsibility() : req.title()).build());
        VolunteerTaskEntity t = taskRepo.save(VolunteerTaskEntity.builder().event(e).assignee(assignee).title(req.title()).status("ASSIGNED").build());
        return new VolunteerTaskDto(t.getId(), e.getId(), e.getTitle(), assignee.getId(), assignee.getFullName(), t.getTitle(), t.getStatus());
    }

    @Override
    public VolunteerTaskDto updateTaskStatus(Long taskId, String status) {
        VolunteerTaskEntity t = taskRepo.findById(taskId).orElseThrow(() -> new ResourceNotFoundException("Task not found"));
        t.setStatus(status);
        VolunteerTaskEntity saved = taskRepo.save(t);
        if ("COMPLETED".equalsIgnoreCase(status)) {
            issueCertificate(t.getAssignee().getId(), t.getEvent().getId(), CertificateType.VOLUNTEER_PARTICIPATION, "Volunteer Excellence — " + t.getEvent().getTitle());
        }
        return new VolunteerTaskDto(saved.getId(), saved.getEvent().getId(), saved.getEvent().getTitle(), saved.getAssignee().getId(), saved.getAssignee().getFullName(), saved.getTitle(), saved.getStatus());
    }

    @Override
    @Transactional(readOnly = true)
    public List<CertificateDto> listMyCertificates() {
        return certRepo.findByUserIdOrderByIssuedAtDesc(currentUser().getId()).stream()
            .map(c -> new CertificateDto(c.getId(), c.getVerificationCode(), c.getUser().getId(), c.getUser().getFullName(), c.getEventId(), c.getCertificateType(), c.getTitle(), c.getIssuedAt())).toList();
    }

    @Override
    public CertificateDto issueCertificate(Long userId, Long eventId, CertificateType type, String title) {
        UserEntity u = userRepo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        CertificateEntity c = certRepo.save(CertificateEntity.builder()
            .verificationCode("CERT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase())
            .user(u).eventId(eventId).certificateType(type).title(title).build());
        return new CertificateDto(c.getId(), c.getVerificationCode(), u.getId(), u.getFullName(), eventId, type, title, c.getIssuedAt());
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationDto> listMyNotifications() {
        return notifRepo.findByUserIdOrderByCreatedAtDesc(currentUser().getId()).stream()
            .map(n -> new NotificationDto(n.getId(), n.getTitle(), n.getMessage(), n.getCategory(), n.getIsRead(), n.getCreatedAt())).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AnnouncementDto> listAnnouncements() {
        return annRepo.findAllByOrderByCreatedAtDesc().stream()
            .map(a -> new AnnouncementDto(a.getId(), a.getTitle(), a.getContent(), a.getCreatedBy(), a.getCreatedAt())).toList();
    }

    @Override
    public AnnouncementDto createAnnouncement(AnnouncementRequest req) {
        AnnouncementEntity a = annRepo.save(AnnouncementEntity.builder().title(req.title()).content(req.content()).createdBy(auditHelper.currentUsername()).build());
        return new AnnouncementDto(a.getId(), a.getTitle(), a.getContent(), a.getCreatedBy(), a.getCreatedAt());
    }

    @Override
    public void reportEvent(ReportContentRequest req) {
        EventEntity e = eventRepo.findById(req.targetId()).orElseThrow(() -> new ResourceNotFoundException("Event not found"));
        eventReportRepo.save(EventReportEntity.builder().event(e).reporterEmail(auditHelper.currentUsername()).reason(req.reason()).build());
    }

    @Override
    public void reportCommunity(ReportContentRequest req) {
        CommunityEntity c = commRepo.findById(req.targetId()).orElseThrow(() -> new ResourceNotFoundException("Community not found"));
        commReportRepo.save(CommunityReportEntity.builder().community(c).reporterEmail(auditHelper.currentUsername()).reason(req.reason()).build());
    }

    @Override
    @Transactional(readOnly = true)
    public List<AuditLogDto> listAuditLogs() {
        return auditLogRepo.findTop150ByOrderByCreatedAtDesc().stream()
            .map(a -> new AuditLogDto(a.getId(), a.getActorUsername(), a.getAction(), a.getEntityType(), a.getEntityId(), a.getDetails(), a.getIpAddress(), a.getCreatedAt())).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Map<String, Object> buildAnalyticsDashboard() {
        List<EventEntity> events = eventRepo.findAll();
        List<BookingEntity> bookings = bookingRepo.findAll();
        List<QrCheckinEntity> checkins = checkinRepo.findAll();
        List<PaymentEntity> payments = paymentRepo.findAll();

        BigDecimal totalRevenue = payments.stream().filter(p -> p.getStatus() == PaymentStatus.SUCCEEDED)
            .map(PaymentEntity::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<String, Object> kpis = new LinkedHashMap<>();
        kpis.put("totalEvents", events.size());
        kpis.put("publishedEvents", events.stream().filter(e -> e.getApprovalStatus() == EventApprovalStatus.PUBLISHED).count());
        kpis.put("pendingApprovals", events.stream().filter(e -> e.getApprovalStatus() == EventApprovalStatus.PENDING_APPROVAL).count());
        kpis.put("totalRegistrations", bookings.stream().mapToInt(BookingEntity::getQuantity).sum());
        kpis.put("totalCheckins", checkins.size());
        kpis.put("ticketRevenue", totalRevenue);
        kpis.put("totalCommunities", commRepo.count());
        kpis.put("volunteerApplications", volAppRepo.count());

        List<Map<String, Object>> byCategory = events.stream()
            .collect(Collectors.groupingBy(e -> e.getCategory().getName(), Collectors.counting()))
            .entrySet().stream().map(e -> Map.<String, Object>of("category", e.getKey(), "events", e.getValue())).toList();

        List<Map<String, Object>> revByEvent = bookings.stream()
            .collect(Collectors.groupingBy(b -> b.getEvent().getTitle(), Collectors.reducing(BigDecimal.ZERO, BookingEntity::getTotalAmount, BigDecimal::add)))
            .entrySet().stream().map(e -> Map.<String, Object>of("event", e.getKey(), "revenue", e.getValue())).toList();

        Map<String, Object> out = new LinkedHashMap<>();
        out.put("kpis", kpis);
        out.put("eventsByCategory", byCategory);
        out.put("revenueByEvent", revByEvent);
        return out;
    }
}

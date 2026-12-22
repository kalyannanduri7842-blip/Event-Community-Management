package com.eventsphere.service.impl;

import com.eventsphere.dto.EventSphereDtos.*;
import com.eventsphere.entity.CoreIdentityEventEntities.*;
import com.eventsphere.entity.TicketingPaymentEntities.*;
import com.eventsphere.entity.VolunteerCertModerationEntities.*;
import com.eventsphere.enums.*;
import com.eventsphere.exception.EventSphereExceptions.*;
import com.eventsphere.repository.EventSphereRepositories.*;
import com.eventsphere.service.EventTicketingService;
import com.eventsphere.util.AuditHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
@Transactional
public class EventTicketingServiceImpl implements EventTicketingService {
    private final EventCategoryRepo catRepo;
    private final EventRepo eventRepo;
    private final EventLocationRepo locRepo;
    private final EventImageRepo imgRepo;
    private final TicketTypeRepo tierRepo;
    private final BookingRepo bookingRepo;
    private final EventRegistrationRepo regRepo;
    private final TicketRepo ticketRepo;
    private final PaymentRepo paymentRepo;
    private final RefundRepo refundRepo;
    private final QrCheckinRepo checkinRepo;
    private final UserRepo userRepo;
    private final NotificationRepo notifRepo;
    private final CertificateRepo certRepo;
    private final SimpMessagingTemplate messagingTemplate;
    private final AuditHelper auditHelper;

    private UserEntity currentUser() {
        return userRepo.findByEmail(auditHelper.currentUsername())
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    private EventDto toEventDto(EventEntity e) {
        EventLocationEntity loc = locRepo.findByEventId(e.getId()).orElse(null);
        String poster = imgRepo.findByEventId(e.getId()).stream().findFirst().map(EventImageEntity::getImageUrl).orElse(null);
        List<TicketTierDto> tiers = tierRepo.findByEventId(e.getId()).stream()
            .map(t -> new TicketTierDto(t.getId(), t.getTierName(), t.getPrice(), t.getTotalQuantity(), t.getSoldQuantity(), t.getTotalQuantity() - t.getSoldQuantity()))
            .toList();
        return new EventDto(
            e.getId(), e.getEventCode(), e.getTitle(), e.getDescription(), e.getCategory().getName(),
            e.getOrganizerEmail(), e.getStartDateTime(), e.getEndDateTime(), e.getRegistrationDeadline(),
            e.getMaxAttendees(), loc != null ? loc.getVenueName() : "TBD", loc != null ? loc.getCity() : "Campus",
            loc != null ? loc.getMode() : "OFFLINE", poster, Boolean.TRUE.equals(e.getFeatured()), Boolean.TRUE.equals(e.getTrending()),
            e.getApprovalStatus(), tiers
        );
    }

    private BookingDto toBookingDto(BookingEntity b) {
        EventLocationEntity loc = locRepo.findByEventId(b.getEvent().getId()).orElse(null);
        List<TicketDto> tks = ticketRepo.findByEventId(b.getEvent().getId()).stream()
            .filter(t -> t.getBooking().getId().equals(b.getId()))
            .map(t -> new TicketDto(t.getId(), t.getTicketCode(), t.getQrToken(), b.getEvent().getTitle(), b.getEvent().getStartDateTime(), loc != null ? loc.getVenueName() : "Main Hall", t.getCheckedIn(), t.getIssuedAt()))
            .toList();
        return new BookingDto(b.getId(), b.getBookingCode(), b.getEvent().getId(), b.getEvent().getTitle(), b.getTicketType().getTierName(), b.getQuantity(), b.getTotalAmount(), b.getStatus(), tks, b.getCreatedAt());
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoryDto> listCategories() {
        return catRepo.findAll().stream().map(c -> new CategoryDto(c.getId(), c.getCode(), c.getName())).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EventDto> discoverEvents(String search, Long categoryId, String city, BigDecimal maxPrice, boolean includeAllStatuses, Pageable pageable) {
        List<EventDto> filtered = eventRepo.findAll().stream()
            .filter(e -> includeAllStatuses || e.getApprovalStatus() == EventApprovalStatus.PUBLISHED)
            .filter(e -> search == null || search.isBlank() || e.getTitle().toLowerCase().contains(search.toLowerCase()))
            .filter(e -> categoryId == null || e.getCategory().getId().equals(categoryId))
            .map(this::toEventDto)
            .filter(d -> city == null || city.isBlank() || d.city().toLowerCase().contains(city.toLowerCase()))
            .filter(d -> maxPrice == null || d.ticketTiers().stream().anyMatch(t -> t.price().compareTo(maxPrice) <= 0))
            .toList();
        return new PageImpl<>(filtered, pageable, filtered.size());
    }

    @Override
    public EventDto createEvent(CreateEventRequest req) {
        if (eventRepo.existsByEventCode(req.eventCode())) {
            throw new ConflictException("Duplicate event code: " + req.eventCode());
        }
        EventCategoryEntity cat = catRepo.findById(req.categoryId()).orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        EventEntity saved = eventRepo.save(EventEntity.builder()
            .eventCode(req.eventCode()).title(req.title()).description(req.description()).category(cat)
            .organizerEmail(auditHelper.currentUsername()).startDateTime(req.startDateTime()).endDateTime(req.endDateTime())
            .registrationDeadline(req.registrationDeadline()).maxAttendees(req.maxAttendees())
            .featured(req.featured()).approvalStatus(EventApprovalStatus.PENDING_APPROVAL).build());
        locRepo.save(EventLocationEntity.builder().event(saved).venueName(req.venueName()).city(req.city()).mode(req.mode()).build());
        if (req.posterUrl() != null && !req.posterUrl().isBlank()) {
            imgRepo.save(EventImageEntity.builder().event(saved).imageUrl(req.posterUrl()).isPoster(true).build());
        }
        for (TicketTierInput t : req.ticketTiers()) {
            tierRepo.save(TicketTypeEntity.builder().event(saved).tierName(t.tierName()).price(t.price()).totalQuantity(t.totalQuantity()).soldQuantity(0).build());
        }
        auditHelper.record("CREATE_EVENT", "EVENT", saved.getId().toString(), saved.getEventCode() + " awaiting approval");
        return toEventDto(saved);
    }

    @Override
    public EventDto updateApprovalStatus(Long eventId, EventApprovalStatus status) {
        EventEntity e = eventRepo.findById(eventId).orElseThrow(() -> new ResourceNotFoundException("Event not found"));
        e.setApprovalStatus(status);
        EventEntity saved = eventRepo.save(e);
        auditHelper.record("EVENT_APPROVAL_UPDATE", "EVENT", eventId.toString(), status.name());
        return toEventDto(saved);
    }

    @Override
    public BookingDto bookTickets(BookTicketRequest req) {
        UserEntity user = currentUser();
        String idemKey = (req.idempotencyKey() != null && !req.idempotencyKey().isBlank())
            ? req.idempotencyKey() : UUID.randomUUID().toString();

        // Idempotent duplicate transaction guard!
        Optional<PaymentEntity> existingPayment = paymentRepo.findByIdempotencyKey(idemKey);
        if (existingPayment.isPresent()) {
            return toBookingDto(existingPayment.get().getBooking());
        }

        EventEntity event = eventRepo.findById(req.eventId()).orElseThrow(() -> new ResourceNotFoundException("Event not found"));
        if (event.getApprovalStatus() != EventApprovalStatus.PUBLISHED) {
            throw new BadRequestException("Event must be PUBLISHED before bookings are accepted");
        }
        TicketTypeEntity tier = tierRepo.findById(req.ticketTypeId()).orElseThrow(() -> new ResourceNotFoundException("Ticket tier not found"));
        if (!tier.getEvent().getId().equals(event.getId())) {
            throw new BadRequestException("Ticket tier does not belong to selected event");
        }
        if (tier.getSoldQuantity() + req.quantity() > tier.getTotalQuantity()) {
            throw new ConflictException("Tickets oversell blocked: only " + (tier.getTotalQuantity() - tier.getSoldQuantity()) + " remaining");
        }

        tier.setSoldQuantity(tier.getSoldQuantity() + req.quantity());
        tierRepo.save(tier);

        BigDecimal total = tier.getPrice().multiply(BigDecimal.valueOf(req.quantity()));
        BookingEntity booking = bookingRepo.save(BookingEntity.builder()
            .bookingCode("BK-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase())
            .event(event).user(user).ticketType(tier).quantity(req.quantity())
            .registrationMode(req.registrationMode()).totalAmount(total).status(BookingStatus.CONFIRMED).build());

        paymentRepo.save(PaymentEntity.builder()
            .paymentRef("PAY-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase())
            .idempotencyKey(idemKey).booking(booking).amount(total)
            .provider("SANDBOX_PAY").status(PaymentStatus.SUCCEEDED).build());

        for (int i = 0; i < req.quantity(); i++) {
            String attendee = (req.attendeeNames() != null && i < req.attendeeNames().size()) ? req.attendeeNames().get(i) : user.getFullName();
            regRepo.save(EventRegistrationEntity.builder().booking(booking).attendeeName(attendee).attendeeEmail(user.getEmail()).build());
            ticketRepo.save(TicketEntity.builder()
                .ticketCode("TKT-" + UUID.randomUUID().toString().substring(0, 7).toUpperCase())
                .qrToken(opaqueQrToken())
                .booking(booking).event(event).user(user).checkedIn(false).build());
        }

        notifRepo.save(NotificationEntity.builder()
            .user(user).title("Booking Confirmed: " + event.getTitle())
            .message("Issued " + req.quantity() + " QR ticket(s) under booking " + booking.getBookingCode())
            .category("BOOKING").build());
        auditHelper.record("BOOK_TICKETS", "BOOKING", booking.getId().toString(), booking.getBookingCode() + " qty=" + req.quantity());
        return toBookingDto(booking);
    }

    @Override
    public BookingDto cancelAndRefundBooking(Long bookingId, String reason) {
        BookingEntity b = bookingRepo.findById(bookingId).orElseThrow(() -> new ResourceNotFoundException("Booking not found"));
        if (b.getStatus() == BookingStatus.CANCELLED || b.getStatus() == BookingStatus.REFUNDED) {
            throw new ConflictException("Booking already cancelled or refunded");
        }
        TicketTypeEntity tier = b.getTicketType();
        tier.setSoldQuantity(Math.max(0, tier.getSoldQuantity() - b.getQuantity()));
        tierRepo.save(tier);

        List<PaymentEntity> pays = paymentRepo.findByBookingId(b.getId());
        for (PaymentEntity p : pays) {
            if (p.getAmount().compareTo(BigDecimal.ZERO) > 0) {
                p.setStatus(PaymentStatus.REFUNDED);
                paymentRepo.save(p);
                refundRepo.save(RefundEntity.builder()
                    .refundRef("REF-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase())
                    .payment(p).amount(p.getAmount()).reason(reason != null ? reason : "Attendee cancellation")
                    .status("PROCESSED").build());
            }
        }
        b.setStatus(b.getTotalAmount().compareTo(BigDecimal.ZERO) > 0 ? BookingStatus.REFUNDED : BookingStatus.CANCELLED);
        BookingEntity saved = bookingRepo.save(b);
        auditHelper.record("REFUND_BOOKING", "BOOKING", b.getId().toString(), saved.getStatus().name());
        return toBookingDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookingDto> listMyBookings() {
        return bookingRepo.findByUserIdOrderByCreatedAtDesc(currentUser().getId()).stream().map(this::toBookingDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<TicketDto> listMyTickets() {
        return ticketRepo.findByUserIdOrderByIssuedAtDesc(currentUser().getId()).stream()
            .map(t -> {
                EventLocationEntity loc = locRepo.findByEventId(t.getEvent().getId()).orElse(null);
                return new TicketDto(t.getId(), t.getTicketCode(), t.getQrToken(), t.getEvent().getTitle(), t.getEvent().getStartDateTime(), loc != null ? loc.getVenueName() : "Campus Hall", t.getCheckedIn(), t.getIssuedAt());
            }).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<PaymentDto> listPayments() {
        return paymentRepo.findAll().stream()
            .map(p -> new PaymentDto(p.getId(), p.getPaymentRef(), p.getIdempotencyKey(), p.getBooking().getId(), p.getAmount(), p.getProvider(), p.getStatus(), p.getPaidAt()))
            .toList();
    }

    @Override
    public QrCheckinDto scanQrTicket(QrScanRequest req) {
        TicketEntity t = ticketRepo.findByQrToken(req.qrToken())
            .orElseThrow(() -> new ResourceNotFoundException("Invalid or unrecognized QR ticket token"));
        if (Boolean.TRUE.equals(t.getCheckedIn()) || checkinRepo.existsByTicketId(t.getId())) {
            throw new ConflictException("Duplicate check-in prevented for ticket " + t.getTicketCode());
        }
        t.setCheckedIn(true);
        ticketRepo.save(t);
        QrCheckinEntity chk = checkinRepo.save(QrCheckinEntity.builder()
            .ticket(t).event(t.getEvent()).verifiedBy(auditHelper.currentUsername())
            .checkinMethod(req.method() != null ? req.method() : "QR_SCAN").build());

        certRepo.save(CertificateEntity.builder()
            .verificationCode("CERT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase())
            .user(t.getUser()).eventId(t.getEvent().getId())
            .certificateType(CertificateType.EVENT_PARTICIPATION)
            .title("Participation Certificate — " + t.getEvent().getTitle()).build());

        QrCheckinDto dto = new QrCheckinDto(chk.getId(), t.getTicketCode(), t.getEvent().getId(), t.getEvent().getTitle(), t.getUser().getFullName(), chk.getVerifiedBy(), chk.getCheckinMethod(), chk.getCheckedInAt());
        messagingTemplate.convertAndSend("/topic/checkins", dto);
        auditHelper.record("QR_CHECKIN", "TICKET", t.getId().toString(), t.getTicketCode());
        return dto;
    }

    @Override
    @Transactional(readOnly = true)
    public List<QrCheckinDto> listEventCheckins(Long eventId) {
        List<QrCheckinEntity> list = eventId != null ? checkinRepo.findByEventId(eventId) : checkinRepo.findAll();
        return list.stream().map(c -> new QrCheckinDto(c.getId(), c.getTicket().getTicketCode(), c.getEvent().getId(), c.getEvent().getTitle(), c.getTicket().getUser().getFullName(), c.getVerifiedBy(), c.getCheckinMethod(), c.getCheckedInAt())).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public String exportAttendeesCsv(Long eventId) {
        List<BookingEntity> bks = eventId != null ? bookingRepo.findByEventId(eventId) : bookingRepo.findAll();
        StringBuilder sb = new StringBuilder("BookingCode,Event,AttendeeName,Email,Tier,Amount,Status\n");
        for (BookingEntity b : bks) {
            sb.append(b.getBookingCode()).append(",")
              .append(b.getEvent().getTitle().replace(",", " ")).append(",")
              .append(b.getUser().getFullName()).append(",")
              .append(b.getUser().getEmail()).append(",")
              .append(b.getTicketType().getTierName()).append(",")
              .append(b.getTotalAmount()).append(",")
              .append(b.getStatus()).append("\n");
        }
        return sb.toString();
    }

    private String opaqueQrToken() {
        try {
            byte[] hash = MessageDigest.getInstance("SHA-256")
                .digest((UUID.randomUUID().toString() + ":" + System.nanoTime()).getBytes(StandardCharsets.UTF_8));
            return "QR-" + Base64.getUrlEncoder().withoutPadding().encodeToString(hash).substring(0, 28);
        } catch (Exception e) {
            return "QR-" + UUID.randomUUID().toString().replace("-", "");
        }
    }
}

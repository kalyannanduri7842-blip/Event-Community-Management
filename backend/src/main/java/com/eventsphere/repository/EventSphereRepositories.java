package com.eventsphere.repository;

import com.eventsphere.entity.CommunityMessagingEntities.*;
import com.eventsphere.entity.CoreIdentityEventEntities.*;
import com.eventsphere.entity.TicketingPaymentEntities.*;
import com.eventsphere.entity.VolunteerCertModerationEntities.*;
import com.eventsphere.enums.RoleType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public class EventSphereRepositories {
    public interface RoleRepo extends JpaRepository<RoleEntity, Long> {
        Optional<RoleEntity> findByName(RoleType name);
    }
    public interface UserRepo extends JpaRepository<UserEntity, Long> {
        Optional<UserEntity> findByEmail(String email);
        boolean existsByEmail(String email);
    }
    public interface UserProfileRepo extends JpaRepository<UserProfileEntity, Long> {
        Optional<UserProfileEntity> findByUserId(Long userId);
    }
    public interface OrganizationRepo extends JpaRepository<OrganizationEntity, Long> {}
    public interface EventCategoryRepo extends JpaRepository<EventCategoryEntity, Long> {}
    public interface EventRepo extends JpaRepository<EventEntity, Long> {
        boolean existsByEventCode(String code);
        Page<EventEntity> findByTitleContainingIgnoreCase(String title, Pageable pageable);
    }
    public interface EventScheduleRepo extends JpaRepository<EventScheduleEntity, Long> {
        List<EventScheduleEntity> findByEventId(Long eventId);
    }
    public interface EventLocationRepo extends JpaRepository<EventLocationEntity, Long> {
        Optional<EventLocationEntity> findByEventId(Long eventId);
    }
    public interface EventImageRepo extends JpaRepository<EventImageEntity, Long> {
        List<EventImageEntity> findByEventId(Long eventId);
    }
    public interface TicketTypeRepo extends JpaRepository<TicketTypeEntity, Long> {
        List<TicketTypeEntity> findByEventId(Long eventId);
    }
    public interface BookingRepo extends JpaRepository<BookingEntity, Long> {
        List<BookingEntity> findByUserIdOrderByCreatedAtDesc(Long userId);
        List<BookingEntity> findByEventId(Long eventId);
    }
    public interface EventRegistrationRepo extends JpaRepository<EventRegistrationEntity, Long> {
        List<EventRegistrationEntity> findByBookingId(Long bookingId);
    }
    public interface TicketRepo extends JpaRepository<TicketEntity, Long> {
        Optional<TicketEntity> findByQrToken(String qrToken);
        List<TicketEntity> findByUserIdOrderByIssuedAtDesc(Long userId);
        List<TicketEntity> findByEventId(Long eventId);
    }
    public interface PaymentRepo extends JpaRepository<PaymentEntity, Long> {
        Optional<PaymentEntity> findByIdempotencyKey(String key);
        List<PaymentEntity> findByBookingId(Long bookingId);
    }
    public interface RefundRepo extends JpaRepository<RefundEntity, Long> {}
    public interface QrCheckinRepo extends JpaRepository<QrCheckinEntity, Long> {
        boolean existsByTicketId(Long ticketId);
        List<QrCheckinEntity> findByEventId(Long eventId);
    }
    public interface CommunityRepo extends JpaRepository<CommunityEntity, Long> {
        boolean existsBySlug(String slug);
    }
    public interface CommunityMemberRepo extends JpaRepository<CommunityMemberEntity, Long> {
        Optional<CommunityMemberEntity> findByCommunityIdAndUserId(Long commId, Long userId);
        List<CommunityMemberEntity> findByUserId(Long userId);
    }
    public interface CommunityPostRepo extends JpaRepository<CommunityPostEntity, Long> {
        List<CommunityPostEntity> findByCommunityIdOrderByCreatedAtDesc(Long commId);
    }
    public interface PostCommentRepo extends JpaRepository<PostCommentEntity, Long> {
        List<PostCommentEntity> findByPostIdOrderByCreatedAtAsc(Long postId);
    }
    public interface PostReactionRepo extends JpaRepository<PostReactionEntity, Long> {
        Optional<PostReactionEntity> findByPostIdAndUserId(Long postId, Long userId);
    }
    public interface MessageRepo extends JpaRepository<MessageEntity, Long> {
        List<MessageEntity> findByChannelTypeAndChannelIdOrderBySentAtAsc(String channelType, Long channelId);
    }
    public interface VolunteerApplicationRepo extends JpaRepository<VolunteerApplicationEntity, Long> {
        List<VolunteerApplicationEntity> findByEventId(Long eventId);
        List<VolunteerApplicationEntity> findByUserId(Long userId);
    }
    public interface VolunteerAssignmentRepo extends JpaRepository<VolunteerAssignmentEntity, Long> {
        List<VolunteerAssignmentEntity> findByUserId(Long userId);
    }
    public interface VolunteerTaskRepo extends JpaRepository<VolunteerTaskEntity, Long> {
        List<VolunteerTaskEntity> findByAssigneeId(Long userId);
    }
    public interface CertificateRepo extends JpaRepository<CertificateEntity, Long> {
        List<CertificateEntity> findByUserIdOrderByIssuedAtDesc(Long userId);
        Optional<CertificateEntity> findByVerificationCode(String code);
    }
    public interface NotificationRepo extends JpaRepository<NotificationEntity, Long> {
        List<NotificationEntity> findByUserIdOrderByCreatedAtDesc(Long userId);
    }
    public interface EventReportRepo extends JpaRepository<EventReportEntity, Long> {}
    public interface CommunityReportRepo extends JpaRepository<CommunityReportEntity, Long> {}
    public interface AnnouncementRepo extends JpaRepository<AnnouncementEntity, Long> {
        List<AnnouncementEntity> findAllByOrderByCreatedAtDesc();
    }
    public interface AuditLogRepo extends JpaRepository<AuditLogEntity, Long> {
        List<AuditLogEntity> findTop150ByOrderByCreatedAtDesc();
    }
}

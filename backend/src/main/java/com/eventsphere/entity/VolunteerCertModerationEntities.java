package com.eventsphere.entity;

import com.eventsphere.entity.CommunityMessagingEntities.CommunityEntity;
import com.eventsphere.entity.CoreIdentityEventEntities.*;
import com.eventsphere.enums.CertificateType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

public class VolunteerCertModerationEntities {

    @Entity(name = "VolunteerApplicationEntity")
    @Table(name = "volunteer_applications")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class VolunteerApplicationEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "event_id", nullable = false)
        private EventEntity event;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "user_id", nullable = false)
        private UserEntity user;
        @Column(nullable = false, length = 300)
        private String skills;
        @Column(nullable = false, length = 30) @Builder.Default
        private String status = "PENDING";
        @CreationTimestamp @Column(name = "applied_at", nullable = false, updatable = false)
        private LocalDateTime appliedAt;
    }

    @Entity(name = "VolunteerAssignmentEntity")
    @Table(name = "volunteer_assignments")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class VolunteerAssignmentEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "event_id", nullable = false)
        private EventEntity event;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "user_id", nullable = false)
        private UserEntity user;
        @Column(name = "team_name", nullable = false, length = 100)
        private String teamName;
        @Column(nullable = false, length = 300)
        private String responsibility;
        @Column(nullable = false) @Builder.Default
        private Boolean attended = false;
    }

    @Entity(name = "VolunteerTaskEntity")
    @Table(name = "volunteer_tasks")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class VolunteerTaskEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "event_id", nullable = false)
        private EventEntity event;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "assignee_user_id", nullable = false)
        private UserEntity assignee;
        @Column(nullable = false, length = 180)
        private String title;
        @Column(nullable = false, length = 30) @Builder.Default
        private String status = "ASSIGNED";
        @Column(name = "due_date")
        private LocalDateTime dueDate;
    }

    @Entity(name = "CertificateEntity")
    @Table(name = "certificates")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class CertificateEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @Column(name = "verification_code", nullable = false, unique = true, length = 60)
        private String verificationCode;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "user_id", nullable = false)
        private UserEntity user;
        @Column(name = "event_id")
        private Long eventId;
        @Enumerated(EnumType.STRING) @Column(name = "certificate_type", nullable = false, length = 50)
        private CertificateType certificateType;
        @Column(nullable = false, length = 200)
        private String title;
        @CreationTimestamp @Column(name = "issued_at", nullable = false, updatable = false)
        private LocalDateTime issuedAt;
    }

    @Entity(name = "NotificationEntity")
    @Table(name = "notifications")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class NotificationEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "user_id", nullable = false)
        private UserEntity user;
        @Column(nullable = false, length = 180)
        private String title;
        @Column(nullable = false, length = 400)
        private String message;
        @Column(nullable = false, length = 40)
        private String category;
        @Column(name = "is_read", nullable = false) @Builder.Default
        private Boolean isRead = false;
        @CreationTimestamp @Column(name = "created_at", nullable = false, updatable = false)
        private LocalDateTime createdAt;
    }

    @Entity(name = "EventReportEntity")
    @Table(name = "event_reports")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class EventReportEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "event_id", nullable = false)
        private EventEntity event;
        @Column(name = "reporter_email", nullable = false, length = 150)
        private String reporterEmail;
        @Column(nullable = false, length = 400)
        private String reason;
        @Column(nullable = false, length = 30) @Builder.Default
        private String status = "OPEN";
        @CreationTimestamp @Column(name = "created_at", nullable = false, updatable = false)
        private LocalDateTime createdAt;
    }

    @Entity(name = "CommunityReportEntity")
    @Table(name = "community_reports")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class CommunityReportEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "community_id", nullable = false)
        private CommunityEntity community;
        @Column(name = "post_id")
        private Long postId;
        @Column(name = "reporter_email", nullable = false, length = 150)
        private String reporterEmail;
        @Column(nullable = false, length = 400)
        private String reason;
        @Column(nullable = false, length = 30) @Builder.Default
        private String status = "OPEN";
        @CreationTimestamp @Column(name = "created_at", nullable = false, updatable = false)
        private LocalDateTime createdAt;
    }

    @Entity(name = "AnnouncementEntity")
    @Table(name = "announcements")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class AnnouncementEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @Column(nullable = false, length = 180)
        private String title;
        @Column(nullable = false, length = 600)
        private String content;
        @Column(name = "created_by", nullable = false, length = 150)
        private String createdBy;
        @CreationTimestamp @Column(name = "created_at", nullable = false, updatable = false)
        private LocalDateTime createdAt;
    }

    @Entity(name = "AuditLogEntity")
    @Table(name = "audit_logs")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class AuditLogEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @Column(name = "actor_username", nullable = false, length = 150)
        private String actorUsername;
        @Column(nullable = false, length = 80)
        private String action;
        @Column(name = "entity_type", nullable = false, length = 80)
        private String entityType;
        @Column(name = "entity_id", length = 80)
        private String entityId;
        @Column(length = 400)
        private String details;
        @Column(name = "ip_address", length = 64)
        private String ipAddress;
        @CreationTimestamp @Column(name = "created_at", nullable = false, updatable = false)
        private LocalDateTime createdAt;
    }
}

package com.eventsphere.entity;

import com.eventsphere.enums.EventApprovalStatus;
import com.eventsphere.enums.RoleType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

public class CoreIdentityEventEntities {

    @Entity(name = "RoleEntity")
    @Table(name = "roles")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class RoleEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @Enumerated(EnumType.STRING) @Column(nullable = false, unique = true, length = 40)
        private RoleType name;
        @Column(length = 255)
        private String description;
    }

    @Entity(name = "UserEntity")
    @Table(name = "users", indexes = @Index(name = "idx_es_users_email", columnList = "email"))
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class UserEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @Column(name = "full_name", nullable = false, length = 120)
        private String fullName;
        @Column(nullable = false, unique = true, length = 150)
        private String email;
        @Column(name = "password_hash", nullable = false, length = 255)
        private String passwordHash;
        @Column(nullable = false) @Builder.Default
        private Boolean active = true;
        @Column(name = "email_verified", nullable = false) @Builder.Default
        private Boolean emailVerified = true;
        @Column(name = "reset_token", length = 100)
        private String resetToken;
        @Column(name = "reset_token_expiry")
        private LocalDateTime resetTokenExpiry;
        @ManyToMany(fetch = FetchType.EAGER)
        @JoinTable(name = "user_roles", joinColumns = @JoinColumn(name = "user_id"), inverseJoinColumns = @JoinColumn(name = "role_id"))
        @Builder.Default
        private Set<RoleEntity> roles = new HashSet<>();
        @CreationTimestamp @Column(name = "created_at", nullable = false, updatable = false)
        private LocalDateTime createdAt;
        @UpdateTimestamp @Column(name = "updated_at", nullable = false)
        private LocalDateTime updatedAt;
    }

    @Entity(name = "UserProfileEntity")
    @Table(name = "user_profiles")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class UserProfileEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @OneToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "user_id", nullable = false, unique = true)
        private UserEntity user;
        @Column(name = "organization_name", length = 150)
        private String organizationName;
        @Column(length = 400)
        private String bio;
        @Column(length = 30)
        private String phone;
        @Column(length = 80)
        private String city;
    }

    @Entity(name = "OrganizationEntity")
    @Table(name = "organizations")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class OrganizationEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @Column(nullable = false, unique = true, length = 40)
        private String code;
        @Column(nullable = false, length = 150)
        private String name;
        @Column(length = 400)
        private String description;
        @Column(nullable = false) @Builder.Default
        private Boolean verified = true;
    }

    @Entity(name = "EventCategoryEntity")
    @Table(name = "event_categories")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class EventCategoryEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @Column(nullable = false, unique = true, length = 40)
        private String code;
        @Column(nullable = false, length = 120)
        private String name;
    }

    @Entity(name = "EventEntity")
    @Table(name = "events")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class EventEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @Version
        private Long version;
        @Column(name = "event_code", nullable = false, unique = true, length = 40)
        private String eventCode;
        @Column(nullable = false, length = 180)
        private String title;
        @Column(nullable = false, length = 1000)
        private String description;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "category_id", nullable = false)
        private EventCategoryEntity category;
        @ManyToOne(fetch = FetchType.EAGER) @JoinColumn(name = "organization_id")
        private OrganizationEntity organization;
        @Column(name = "organizer_email", nullable = false, length = 150)
        private String organizerEmail;
        @Column(name = "start_date_time", nullable = false)
        private LocalDateTime startDateTime;
        @Column(name = "end_date_time", nullable = false)
        private LocalDateTime endDateTime;
        @Column(name = "registration_deadline", nullable = false)
        private LocalDateTime registrationDeadline;
        @Column(name = "max_attendees", nullable = false)
        private Integer maxAttendees;
        @Column(nullable = false) @Builder.Default
        private Boolean featured = false;
        @Column(nullable = false) @Builder.Default
        private Boolean trending = false;
        @Column(nullable = false, length = 30) @Builder.Default
        private String visibility = "PUBLIC";
        @Enumerated(EnumType.STRING) @Column(name = "approval_status", nullable = false, length = 30)
        @Builder.Default
        private EventApprovalStatus approvalStatus = EventApprovalStatus.PENDING_APPROVAL;
        @CreationTimestamp @Column(name = "created_at", nullable = false, updatable = false)
        private LocalDateTime createdAt;
    }

    @Entity(name = "EventScheduleEntity")
    @Table(name = "event_schedules")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class EventScheduleEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "event_id", nullable = false)
        private EventEntity event;
        @Column(name = "session_title", nullable = false, length = 180)
        private String sessionTitle;
        @Column(name = "speaker_name", length = 120)
        private String speakerName;
        @Column(name = "start_time", nullable = false)
        private LocalDateTime startTime;
        @Column(name = "end_time", nullable = false)
        private LocalDateTime endTime;
    }

    @Entity(name = "EventLocationEntity")
    @Table(name = "event_locations")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class EventLocationEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @OneToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "event_id", nullable = false, unique = true)
        private EventEntity event;
        @Column(name = "venue_name", nullable = false, length = 150)
        private String venueName;
        @Column(nullable = false, length = 100)
        private String city;
        @Column(nullable = false, length = 30)
        private String mode;
        @Column(name = "meeting_url", length = 255)
        private String meetingUrl;
    }

    @Entity(name = "EventImageEntity")
    @Table(name = "event_images")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class EventImageEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "event_id", nullable = false)
        private EventEntity event;
        @Column(name = "image_url", nullable = false, length = 300)
        private String imageUrl;
        @Column(name = "is_poster", nullable = false) @Builder.Default
        private Boolean isPoster = true;
    }
}

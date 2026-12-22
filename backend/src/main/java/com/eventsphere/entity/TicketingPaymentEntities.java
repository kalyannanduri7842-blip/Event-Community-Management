package com.eventsphere.entity;

import com.eventsphere.entity.CoreIdentityEventEntities.*;
import com.eventsphere.enums.*;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TicketingPaymentEntities {

    @Entity(name = "TicketTypeEntity")
    @Table(name = "ticket_types")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class TicketTypeEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @Version
        private Long version;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "event_id", nullable = false)
        private EventEntity event;
        @Column(name = "tier_name", nullable = false, length = 100)
        private String tierName;
        @Column(nullable = false, precision = 19, scale = 2)
        private BigDecimal price;
        @Column(name = "total_quantity", nullable = false)
        private Integer totalQuantity;
        @Column(name = "sold_quantity", nullable = false) @Builder.Default
        private Integer soldQuantity = 0;
    }

    @Entity(name = "BookingEntity")
    @Table(name = "bookings")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class BookingEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @Column(name = "booking_code", nullable = false, unique = true, length = 50)
        private String bookingCode;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "event_id", nullable = false)
        private EventEntity event;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "user_id", nullable = false)
        private UserEntity user;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "ticket_type_id", nullable = false)
        private TicketTypeEntity ticketType;
        @Column(nullable = false)
        private Integer quantity;
        @Column(name = "registration_mode", nullable = false, length = 30)
        private String registrationMode;
        @Column(name = "total_amount", nullable = false, precision = 19, scale = 2)
        private BigDecimal totalAmount;
        @Enumerated(EnumType.STRING) @Column(nullable = false, length = 30)
        private BookingStatus status;
        @CreationTimestamp @Column(name = "created_at", nullable = false, updatable = false)
        private LocalDateTime createdAt;
    }

    @Entity(name = "EventRegistrationEntity")
    @Table(name = "event_registrations")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class EventRegistrationEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "booking_id", nullable = false)
        private BookingEntity booking;
        @Column(name = "attendee_name", nullable = false, length = 120)
        private String attendeeName;
        @Column(name = "attendee_email", nullable = false, length = 150)
        private String attendeeEmail;
    }

    @Entity(name = "TicketEntity")
    @Table(name = "tickets")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class TicketEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @Column(name = "ticket_code", nullable = false, unique = true, length = 50)
        private String ticketCode;
        // Opaque non-guessable token strictly excluding PII!
        @Column(name = "qr_token", nullable = false, unique = true, length = 120)
        private String qrToken;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "booking_id", nullable = false)
        private BookingEntity booking;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "event_id", nullable = false)
        private EventEntity event;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "user_id", nullable = false)
        private UserEntity user;
        @Column(name = "checked_in", nullable = false) @Builder.Default
        private Boolean checkedIn = false;
        @CreationTimestamp @Column(name = "issued_at", nullable = false, updatable = false)
        private LocalDateTime issuedAt;
    }

    @Entity(name = "PaymentEntity")
    @Table(name = "payments")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class PaymentEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @Column(name = "payment_ref", nullable = false, unique = true, length = 60)
        private String paymentRef;
        @Column(name = "idempotency_key", nullable = false, unique = true, length = 80)
        private String idempotencyKey;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "booking_id", nullable = false)
        private BookingEntity booking;
        @Column(nullable = false, precision = 19, scale = 2)
        private BigDecimal amount;
        @Column(nullable = false, length = 40)
        private String provider;
        @Enumerated(EnumType.STRING) @Column(nullable = false, length = 30)
        private PaymentStatus status;
        @CreationTimestamp @Column(name = "paid_at", nullable = false, updatable = false)
        private LocalDateTime paidAt;
    }

    @Entity(name = "RefundEntity")
    @Table(name = "refunds")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class RefundEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @Column(name = "refund_ref", nullable = false, unique = true, length = 60)
        private String refundRef;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "payment_id", nullable = false)
        private PaymentEntity payment;
        @Column(nullable = false, precision = 19, scale = 2)
        private BigDecimal amount;
        @Column(nullable = false, length = 300)
        private String reason;
        @Column(nullable = false, length = 30)
        private String status;
        @CreationTimestamp @Column(name = "processed_at", nullable = false, updatable = false)
        private LocalDateTime processedAt;
    }

    @Entity(name = "QrCheckinEntity")
    @Table(name = "qr_checkins")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class QrCheckinEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @OneToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "ticket_id", nullable = false, unique = true)
        private TicketEntity ticket;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "event_id", nullable = false)
        private EventEntity event;
        @Column(name = "verified_by", nullable = false, length = 150)
        private String verifiedBy;
        @Column(name = "checkin_method", nullable = false, length = 30)
        private String checkinMethod;
        @CreationTimestamp @Column(name = "checked_in_at", nullable = false, updatable = false)
        private LocalDateTime checkedInAt;
    }
}

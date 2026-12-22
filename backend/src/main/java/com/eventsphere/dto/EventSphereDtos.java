package com.eventsphere.dto;

import com.eventsphere.enums.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class EventSphereDtos {
    public record ApiResponse<T>(boolean success, String message, T data) {
        public static <T> ApiResponse<T> ok(T data) { return new ApiResponse<>(true, "OK", data); }
        public static <T> ApiResponse<T> ok(String msg, T data) { return new ApiResponse<>(true, msg, data); }
    }

    public record LoginRequest(@NotBlank @Email String email, @NotBlank String password) {}
    public record RegisterRequest(@NotBlank String fullName, @NotBlank @Email String email, @NotBlank @Size(min = 6) String password, RoleType role, String organizationName, String city) {}
    public record AuthUserDto(Long id, String fullName, String email, List<String> roles, Boolean active, Boolean emailVerified, String organizationName, String city) {}
    public record AuthResponse(String accessToken, AuthUserDto user) {}

    public record CategoryDto(Long id, String code, String name) {}
    public record TicketTierInput(@NotBlank String tierName, @NotNull @DecimalMin("0.00") BigDecimal price, @NotNull @Min(1) Integer totalQuantity) {}
    public record TicketTierDto(Long id, String tierName, BigDecimal price, Integer totalQuantity, Integer soldQuantity, int availableQuantity) {}
    public record CreateEventRequest(@NotBlank String eventCode, @NotBlank String title, @NotBlank String description, @NotNull Long categoryId, @NotNull LocalDateTime startDateTime, @NotNull LocalDateTime endDateTime, @NotNull LocalDateTime registrationDeadline, @NotNull @Min(1) Integer maxAttendees, @NotBlank String venueName, @NotBlank String city, @NotBlank String mode, String posterUrl, boolean featured, @NotEmpty List<TicketTierInput> ticketTiers) {}
    public record EventDto(Long id, String eventCode, String title, String description, String categoryName, String organizerEmail, LocalDateTime startDateTime, LocalDateTime endDateTime, LocalDateTime registrationDeadline, Integer maxAttendees, String venueName, String city, String mode, String posterUrl, boolean featured, boolean trending, EventApprovalStatus approvalStatus, List<TicketTierDto> ticketTiers) {}

    public record BookTicketRequest(@NotNull Long eventId, @NotNull Long ticketTypeId, @NotNull @Min(1) @Max(10) Integer quantity, @NotBlank String registrationMode, List<String> attendeeNames, String idempotencyKey) {}
    public record TicketDto(Long id, String ticketCode, String qrToken, String eventTitle, LocalDateTime startDateTime, String venueName, Boolean checkedIn, LocalDateTime issuedAt) {}
    public record BookingDto(Long id, String bookingCode, Long eventId, String eventTitle, String tierName, Integer quantity, BigDecimal totalAmount, BookingStatus status, List<TicketDto> tickets, LocalDateTime createdAt) {}
    public record PaymentDto(Long id, String paymentRef, String idempotencyKey, Long bookingId, BigDecimal amount, String provider, PaymentStatus status, LocalDateTime paidAt) {}
    public record QrScanRequest(@NotBlank String qrToken, String method) {}
    public record QrCheckinDto(Long id, String ticketCode, Long eventId, String eventTitle, String attendeeName, String verifiedBy, String checkinMethod, LocalDateTime checkedInAt) {}

    public record CommunityCreate(@NotBlank String slug, @NotBlank String name, @NotBlank String description, String visibility) {}
    public record CommunityDto(Long id, String slug, String name, String description, String visibility, String adminEmail, int memberCount) {}
    public record PostCreate(@NotBlank String title, @NotBlank String content) {}
    public record PostDto(Long id, Long communityId, String communityName, String authorName, String title, String content, int likesCount, boolean flagged, LocalDateTime createdAt) {}
    public record MessageCreate(@NotBlank String channelType, @NotNull Long channelId, @NotBlank String body) {}
    public record MessageDto(Long id, String channelType, Long channelId, String senderName, String senderEmail, String body, LocalDateTime sentAt) {}

    public record VolunteerApplyRequest(@NotNull Long eventId, @NotBlank String skills) {}
    public record VolunteerAppDto(Long id, Long eventId, String eventTitle, Long userId, String userName, String skills, String status, LocalDateTime appliedAt) {}
    public record VolunteerTaskCreate(@NotNull Long eventId, @NotNull Long assigneeUserId, @NotBlank String title, String teamName, String responsibility) {}
    public record VolunteerTaskDto(Long id, Long eventId, String eventTitle, Long assigneeUserId, String assigneeName, String title, String status) {}
    public record CertificateDto(Long id, String verificationCode, Long userId, String holderName, Long eventId, CertificateType certificateType, String title, LocalDateTime issuedAt) {}

    public record NotificationDto(Long id, String title, String message, String category, Boolean isRead, LocalDateTime createdAt) {}
    public record AnnouncementRequest(@NotBlank String title, @NotBlank String content) {}
    public record AnnouncementDto(Long id, String title, String content, String createdBy, LocalDateTime createdAt) {}
    public record ReportContentRequest(@NotNull Long targetId, @NotBlank String reason) {}
    public record AuditLogDto(Long id, String actorUsername, String action, String entityType, String entityId, String details, String ipAddress, LocalDateTime createdAt) {}
}

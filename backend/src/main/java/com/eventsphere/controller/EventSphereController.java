package com.eventsphere.controller;

import com.eventsphere.dto.EventSphereDtos.*;
import com.eventsphere.enums.EventApprovalStatus;
import com.eventsphere.service.AuthService;
import com.eventsphere.service.EventTicketingService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class EventSphereController {
    private final AuthService authService;
    private final EventTicketingService eventService;

    @GetMapping("/health")
    public Map<String, Object> health() {
        return Map.of("success", true, "status", "UP", "service", "EVENTSPHERE Enterprise Event and Community API");
    }

    @PostMapping("/auth/login")
    public ApiResponse<AuthResponse> login(@Valid @RequestBody LoginRequest req, HttpServletRequest hreq) {
        return ApiResponse.ok("Login successful", authService.login(req, hreq.getRemoteAddr()));
    }

    @PostMapping("/auth/register")
    public ResponseEntity<ApiResponse<AuthResponse>> register(@Valid @RequestBody RegisterRequest req, HttpServletRequest hreq) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Registered", authService.register(req, hreq.getRemoteAddr())));
    }

    @GetMapping("/auth/me")
    public ApiResponse<AuthUserDto> me() { return ApiResponse.ok(authService.currentProfile()); }

    @GetMapping("/users")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public ApiResponse<List<AuthUserDto>> users() { return ApiResponse.ok(authService.listUsers()); }

    @PatchMapping("/users/{id}/status")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public ApiResponse<AuthUserDto> toggleUser(@PathVariable Long id, @RequestParam boolean active) {
        return ApiResponse.ok(authService.toggleUserActive(id, active));
    }

    @GetMapping("/events/categories")
    public ApiResponse<List<CategoryDto>> categories() { return ApiResponse.ok(eventService.listCategories()); }

    @GetMapping("/events")
    public ApiResponse<Page<EventDto>> discoverEvents(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(defaultValue = "false") boolean includeAll,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ApiResponse.ok(eventService.discoverEvents(search, categoryId, city, maxPrice, includeAll, PageRequest.of(page, size)));
    }

    @PostMapping("/events")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','EVENT_ORGANIZER','COMMUNITY_ADMIN')")
    public ResponseEntity<ApiResponse<EventDto>> createEvent(@Valid @RequestBody CreateEventRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Event submitted for approval", eventService.createEvent(req)));
    }

    @PatchMapping("/events/{id}/approval")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','COMMUNITY_ADMIN')")
    public ApiResponse<EventDto> approveEvent(@PathVariable Long id, @RequestParam EventApprovalStatus status) {
        return ApiResponse.ok("Event status updated", eventService.updateApprovalStatus(id, status));
    }

    @PostMapping("/bookings")
    public ResponseEntity<ApiResponse<BookingDto>> bookTickets(@Valid @RequestBody BookTicketRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Booking confirmed with QR tickets", eventService.bookTickets(req)));
    }

    @PostMapping("/bookings/{id}/refund")
    public ApiResponse<BookingDto> refundBooking(@PathVariable Long id, @RequestParam(required = false) String reason) {
        return ApiResponse.ok("Refund processed and inventory released", eventService.cancelAndRefundBooking(id, reason));
    }

    @GetMapping("/bookings/me")
    public ApiResponse<List<BookingDto>> myBookings() { return ApiResponse.ok(eventService.listMyBookings()); }

    @GetMapping("/tickets/me")
    public ApiResponse<List<TicketDto>> myTickets() { return ApiResponse.ok(eventService.listMyTickets()); }

    @GetMapping("/payments")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','EVENT_ORGANIZER')")
    public ApiResponse<List<PaymentDto>> listPayments() { return ApiResponse.ok(eventService.listPayments()); }

    @PostMapping("/checkins/scan")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','EVENT_ORGANIZER','EVENT_STAFF','VOLUNTEER')")
    public ResponseEntity<ApiResponse<QrCheckinDto>> scanQr(@Valid @RequestBody QrScanRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Attendee checked in cleanly", eventService.scanQrTicket(req)));
    }

    @GetMapping("/checkins")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','EVENT_ORGANIZER','EVENT_STAFF')")
    public ApiResponse<List<QrCheckinDto>> listCheckins(@RequestParam(required = false) Long eventId) {
        return ApiResponse.ok(eventService.listEventCheckins(eventId));
    }

    @GetMapping("/reports/attendees/csv")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','EVENT_ORGANIZER','EVENT_STAFF')")
    public ResponseEntity<String> exportCsv(@RequestParam(required = false) Long eventId) {
        return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=eventsphere-attendees.csv")
            .contentType(MediaType.parseMediaType("text/csv"))
            .body(eventService.exportAttendeesCsv(eventId));
    }
}

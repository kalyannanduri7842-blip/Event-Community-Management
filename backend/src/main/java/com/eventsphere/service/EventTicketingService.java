package com.eventsphere.service;

import com.eventsphere.dto.EventSphereDtos.*;
import com.eventsphere.enums.EventApprovalStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.math.BigDecimal;
import java.util.List;

public interface EventTicketingService {
    List<CategoryDto> listCategories();
    Page<EventDto> discoverEvents(String search, Long categoryId, String city, BigDecimal maxPrice, boolean includeAllStatuses, Pageable pageable);
    EventDto createEvent(CreateEventRequest request);
    EventDto updateApprovalStatus(Long eventId, EventApprovalStatus status);
    BookingDto bookTickets(BookTicketRequest request);
    BookingDto cancelAndRefundBooking(Long bookingId, String reason);
    List<BookingDto> listMyBookings();
    List<TicketDto> listMyTickets();
    List<PaymentDto> listPayments();
    QrCheckinDto scanQrTicket(QrScanRequest request);
    List<QrCheckinDto> listEventCheckins(Long eventId);
    String exportAttendeesCsv(Long eventId);
}

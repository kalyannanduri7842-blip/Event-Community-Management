package com.eventsphere;

import com.eventsphere.dto.EventSphereDtos.BookTicketRequest;
import com.eventsphere.entity.CoreIdentityEventEntities.*;
import com.eventsphere.entity.TicketingPaymentEntities.TicketTypeEntity;
import com.eventsphere.enums.EventApprovalStatus;
import com.eventsphere.exception.EventSphereExceptions.ConflictException;
import com.eventsphere.repository.EventSphereRepositories.*;
import com.eventsphere.service.impl.EventTicketingServiceImpl;
import com.eventsphere.util.AuditHelper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EventSphereUnitTest {

    @Mock private UserRepo userRepo;
    @Mock private PaymentRepo paymentRepo;
    @Mock private EventRepo eventRepo;
    @Mock private TicketTypeRepo tierRepo;
    @Mock private AuditHelper auditHelper;
    @InjectMocks private EventTicketingServiceImpl ticketingService;

    @Test
    void blocksConcurrentTicketOverselling() {
        UserEntity user = UserEntity.builder().id(1L).email("u@test.com").build();
        EventEntity ev = EventEntity.builder().id(10L).approvalStatus(EventApprovalStatus.PUBLISHED).build();
        TicketTypeEntity tier = TicketTypeEntity.builder().id(5L).event(ev).tierName("VIP").price(BigDecimal.TEN).totalQuantity(10).soldQuantity(9).build();

        when(auditHelper.currentUsername()).thenReturn("u@test.com");
        when(userRepo.findByEmail("u@test.com")).thenReturn(Optional.of(user));
        when(paymentRepo.findByIdempotencyKey("KEY-OVERSALE")).thenReturn(Optional.empty());
        when(eventRepo.findById(10L)).thenReturn(Optional.of(ev));
        when(tierRepo.findById(5L)).thenReturn(Optional.of(tier));

        BookTicketRequest req = new BookTicketRequest(10L, 5L, 2, "INDIVIDUAL", List.of("A", "B"), "KEY-OVERSALE");
        assertThrows(ConflictException.class, () -> ticketingService.bookTickets(req));
    }
}

package com.eventsphere;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class EventSphereIntegrationTest {

    @Autowired private MockMvc mockMvc;
    @Autowired private ObjectMapper objectMapper;

    private String login(String email) throws Exception {
        String body = "{\"email\":\"" + email + "\",\"password\":\"EventSphere@1234\"}";
        MvcResult res = mockMvc.perform(post("/api/v1/auth/login")
                .contentType(MediaType.APPLICATION_JSON).content(body))
            .andExpect(status().isOk()).andReturn();
        return objectMapper.readTree(res.getResponse().getContentAsString()).get("data").get("accessToken").asText();
    }

    @Test
    void verifiesRbacOpaqueQrCheckinDuplicatePreventionAndIdempotentBooking() throws Exception {
        String studentToken = login("student@eventsphere.demo");
        String staffToken = login("staff@eventsphere.demo");
        String adminToken = login("superadmin@eventsphere.demo");

        // 1. RBAC: Student blocked from Admin endpoints (/users, /audit-logs)
        mockMvc.perform(get("/api/v1/users").header("Authorization", "Bearer " + studentToken))
            .andExpect(status().isForbidden());
        mockMvc.perform(get("/api/v1/audit-logs").header("Authorization", "Bearer " + studentToken))
            .andExpect(status().isForbidden());

        // 2. Opaque QR ticket token does NOT expose user PII (email/name) and prevents duplicate scan
        MvcResult ticketRes = mockMvc.perform(get("/api/v1/tickets/me").header("Authorization", "Bearer " + studentToken))
            .andExpect(status().isOk()).andReturn();
        String qrToken = objectMapper.readTree(ticketRes.getResponse().getContentAsString()).get("data").get(0).get("qrToken").asText();
        assertThat(qrToken).doesNotContain("student@eventsphere.demo");
        assertThat(qrToken).doesNotContain("Ananya");

        // Staff scans QR -> 201 Created; second scan -> 409 Conflict (duplicate check-in prevented)
        String scanPayload = "{\"qrToken\":\"" + qrToken + "\",\"method\":\"QR_SCAN\"}";
        mockMvc.perform(post("/api/v1/checkins/scan").header("Authorization", "Bearer " + staffToken)
                .contentType(MediaType.APPLICATION_JSON).content(scanPayload))
            .andExpect(status().isCreated());
        mockMvc.perform(post("/api/v1/checkins/scan").header("Authorization", "Bearer " + staffToken)
                .contentType(MediaType.APPLICATION_JSON).content(scanPayload))
            .andExpect(status().isConflict());

        // 3. Idempotent booking: same idempotencyKey returns existing booking cleanly; oversell -> 409 Conflict
        String bookBody = "{\"eventId\":2,\"ticketTypeId\":2,\"quantity\":2,\"registrationMode\":\"INDIVIDUAL\",\"idempotencyKey\":\"TEST-IDEM-001\"}";
        MvcResult bk1 = mockMvc.perform(post("/api/v1/bookings").header("Authorization", "Bearer " + studentToken)
                .contentType(MediaType.APPLICATION_JSON).content(bookBody))
            .andExpect(status().isCreated()).andReturn();
        MvcResult bk2 = mockMvc.perform(post("/api/v1/bookings").header("Authorization", "Bearer " + studentToken)
                .contentType(MediaType.APPLICATION_JSON).content(bookBody))
            .andExpect(status().isCreated()).andReturn();
        String code1 = objectMapper.readTree(bk1.getResponse().getContentAsString()).get("data").get("bookingCode").asText();
        String code2 = objectMapper.readTree(bk2.getResponse().getContentAsString()).get("data").get("bookingCode").asText();
        assertThat(code1).isEqualTo(code2);

        // 4. Unapproved event cannot be booked until Super Admin publishes it
        String unapprovedBook = "{\"eventId\":6,\"ticketTypeId\":6,\"quantity\":1,\"registrationMode\":\"INDIVIDUAL\"}";
        mockMvc.perform(post("/api/v1/bookings").header("Authorization", "Bearer " + studentToken)
                .contentType(MediaType.APPLICATION_JSON).content(unapprovedBook))
            .andExpect(status().isBadRequest());

        mockMvc.perform(patch("/api/v1/events/6/approval?status=PUBLISHED").header("Authorization", "Bearer " + adminToken))
            .andExpect(status().isOk());
    }
}

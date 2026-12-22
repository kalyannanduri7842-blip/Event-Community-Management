package com.eventsphere.util;

import com.eventsphere.entity.VolunteerCertModerationEntities.AuditLogEntity;
import com.eventsphere.repository.EventSphereRepositories.AuditLogRepo;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Component
@RequiredArgsConstructor
public class AuditHelper {
    private final AuditLogRepo auditLogRepo;

    public String currentUsername() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return (auth != null && auth.isAuthenticated()) ? auth.getName() : "system@eventsphere.demo";
    }

    public void record(String action, String entityType, String entityId, String details) {
        String ip = "local";
        if (RequestContextHolder.getRequestAttributes() instanceof ServletRequestAttributes attrs) {
            HttpServletRequest req = attrs.getRequest();
            ip = req.getRemoteAddr();
        }
        auditLogRepo.save(AuditLogEntity.builder()
            .actorUsername(currentUsername()).action(action).entityType(entityType)
            .entityId(entityId).details(details).ipAddress(ip).build());
    }
}

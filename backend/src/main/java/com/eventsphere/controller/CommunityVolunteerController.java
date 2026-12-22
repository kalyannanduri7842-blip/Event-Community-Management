package com.eventsphere.controller;

import com.eventsphere.dto.EventSphereDtos.*;
import com.eventsphere.enums.CertificateType;
import com.eventsphere.service.CommunityVolunteerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class CommunityVolunteerController {
    private final CommunityVolunteerService service;

    @GetMapping("/communities")
    public ApiResponse<List<CommunityDto>> communities() { return ApiResponse.ok(service.listCommunities()); }

    @PostMapping("/communities")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','COMMUNITY_ADMIN','EVENT_ORGANIZER')")
    public ResponseEntity<ApiResponse<CommunityDto>> createCommunity(@Valid @RequestBody CommunityCreate req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Community created", service.createCommunity(req)));
    }

    @PostMapping("/communities/{id}/join")
    public ApiResponse<Void> joinCommunity(@PathVariable Long id) {
        service.joinCommunity(id);
        return ApiResponse.ok("Membership recorded", null);
    }

    @GetMapping("/communities/posts")
    public ApiResponse<List<PostDto>> posts(@RequestParam(required = false) Long communityId) {
        return ApiResponse.ok(service.listPosts(communityId));
    }

    @PostMapping("/communities/{id}/posts")
    public ResponseEntity<ApiResponse<PostDto>> createPost(@PathVariable Long id, @Valid @RequestBody PostCreate req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Post published", service.createPost(id, req)));
    }

    @PostMapping("/communities/posts/{postId}/like")
    public ApiResponse<Void> toggleLike(@PathVariable Long postId) {
        service.toggleLike(postId);
        return ApiResponse.ok("Reaction toggled", null);
    }

    @GetMapping("/messages")
    public ApiResponse<List<MessageDto>> messages(@RequestParam(defaultValue = "COMMUNITY") String channelType, @RequestParam(defaultValue = "1") Long channelId) {
        return ApiResponse.ok(service.listMessages(channelType, channelId));
    }

    @PostMapping("/messages")
    public ResponseEntity<ApiResponse<MessageDto>> sendMessage(@Valid @RequestBody MessageCreate req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Message broadcast", service.sendMessage(req)));
    }

    @GetMapping("/volunteers/applications")
    public ApiResponse<List<VolunteerAppDto>> volunteerApps(@RequestParam(required = false) Long eventId) {
        return ApiResponse.ok(service.listVolunteerApplications(eventId));
    }

    @PostMapping("/volunteers/apply")
    public ResponseEntity<ApiResponse<VolunteerAppDto>> applyVolunteer(@Valid @RequestBody VolunteerApplyRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Volunteer application submitted", service.applyVolunteer(req)));
    }

    @PatchMapping("/volunteers/applications/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','EVENT_ORGANIZER','COMMUNITY_ADMIN')")
    public ApiResponse<VolunteerAppDto> approveVolunteer(@PathVariable Long id, @RequestParam String status) {
        return ApiResponse.ok("Application updated", service.approveVolunteer(id, status));
    }

    @GetMapping("/volunteers/tasks")
    public ApiResponse<List<VolunteerTaskDto>> tasks() { return ApiResponse.ok(service.listVolunteerTasks()); }

    @PostMapping("/volunteers/tasks")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','EVENT_ORGANIZER')")
    public ResponseEntity<ApiResponse<VolunteerTaskDto>> createTask(@Valid @RequestBody VolunteerTaskCreate req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Task assigned", service.createVolunteerTask(req)));
    }

    @PatchMapping("/volunteers/tasks/{id}/status")
    public ApiResponse<VolunteerTaskDto> updateTask(@PathVariable Long id, @RequestParam String status) {
        return ApiResponse.ok("Task updated", service.updateTaskStatus(id, status));
    }

    @GetMapping("/certificates/me")
    public ApiResponse<List<CertificateDto>> myCertificates() { return ApiResponse.ok(service.listMyCertificates()); }

    @PostMapping("/certificates")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','EVENT_ORGANIZER')")
    public ResponseEntity<ApiResponse<CertificateDto>> issueCert(@RequestParam Long userId, @RequestParam Long eventId, @RequestParam CertificateType type, @RequestParam String title) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Certificate issued", service.issueCertificate(userId, eventId, type, title)));
    }

    @GetMapping("/notifications/me")
    public ApiResponse<List<NotificationDto>> notifications() { return ApiResponse.ok(service.listMyNotifications()); }

    @GetMapping("/announcements")
    public ApiResponse<List<AnnouncementDto>> announcements() { return ApiResponse.ok(service.listAnnouncements()); }

    @PostMapping("/announcements")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','EVENT_ORGANIZER','COMMUNITY_ADMIN')")
    public ResponseEntity<ApiResponse<AnnouncementDto>> postAnnouncement(@Valid @RequestBody AnnouncementRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Announcement broadcast", service.createAnnouncement(req)));
    }

    @PostMapping("/reports/event")
    public ResponseEntity<ApiResponse<Void>> reportEvent(@Valid @RequestBody ReportContentRequest req) {
        service.reportEvent(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Report submitted", null));
    }

    @PostMapping("/reports/community")
    public ResponseEntity<ApiResponse<Void>> reportCommunity(@Valid @RequestBody ReportContentRequest req) {
        service.reportCommunity(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Community report submitted", null));
    }

    @GetMapping("/analytics/dashboard")
    public ApiResponse<Map<String, Object>> analytics() { return ApiResponse.ok(service.buildAnalyticsDashboard()); }

    @GetMapping("/audit-logs")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public ApiResponse<List<AuditLogDto>> auditLogs() { return ApiResponse.ok(service.listAuditLogs()); }
}

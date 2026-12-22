package com.eventsphere.service;

import com.eventsphere.dto.EventSphereDtos.*;
import com.eventsphere.enums.CertificateType;
import java.util.List;
import java.util.Map;

public interface CommunityVolunteerService {
    List<CommunityDto> listCommunities();
    CommunityDto createCommunity(CommunityCreate request);
    void joinCommunity(Long communityId);
    List<PostDto> listPosts(Long communityId);
    PostDto createPost(Long communityId, PostCreate request);
    void toggleLike(Long postId);
    List<MessageDto> listMessages(String channelType, Long channelId);
    MessageDto sendMessage(MessageCreate request);
    List<VolunteerAppDto> listVolunteerApplications(Long eventId);
    VolunteerAppDto applyVolunteer(VolunteerApplyRequest request);
    VolunteerAppDto approveVolunteer(Long applicationId, String status);
    List<VolunteerTaskDto> listVolunteerTasks();
    VolunteerTaskDto createVolunteerTask(VolunteerTaskCreate request);
    VolunteerTaskDto updateTaskStatus(Long taskId, String status);
    List<CertificateDto> listMyCertificates();
    CertificateDto issueCertificate(Long userId, Long eventId, CertificateType type, String title);
    List<NotificationDto> listMyNotifications();
    List<AnnouncementDto> listAnnouncements();
    AnnouncementDto createAnnouncement(AnnouncementRequest request);
    void reportEvent(ReportContentRequest request);
    void reportCommunity(ReportContentRequest request);
    List<AuditLogDto> listAuditLogs();
    Map<String, Object> buildAnalyticsDashboard();
}

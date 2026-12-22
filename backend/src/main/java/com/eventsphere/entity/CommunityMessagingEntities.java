package com.eventsphere.entity;

import com.eventsphere.entity.CoreIdentityEventEntities.UserEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

public class CommunityMessagingEntities {

    @Entity(name = "CommunityEntity")
    @Table(name = "communities")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class CommunityEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @Column(nullable = false, unique = true, length = 60)
        private String slug;
        @Column(nullable = false, length = 150)
        private String name;
        @Column(nullable = false, length = 500)
        private String description;
        @Column(nullable = false, length = 30)
        @Builder.Default
        private String visibility = "PUBLIC";
        @Column(name = "admin_email", nullable = false, length = 150)
        private String adminEmail;
        @CreationTimestamp @Column(name = "created_at", nullable = false, updatable = false)
        private LocalDateTime createdAt;
    }

    @Entity(name = "CommunityMemberEntity")
    @Table(name = "community_members", uniqueConstraints = @UniqueConstraint(name = "uk_comm_member", columnNames = {"community_id", "user_id"}))
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class CommunityMemberEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "community_id", nullable = false)
        private CommunityEntity community;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "user_id", nullable = false)
        private UserEntity user;
        @Column(nullable = false, length = 30)
        private String status;
        @CreationTimestamp @Column(name = "joined_at", nullable = false, updatable = false)
        private LocalDateTime joinedAt;
    }

    @Entity(name = "CommunityPostEntity")
    @Table(name = "community_posts")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class CommunityPostEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "community_id", nullable = false)
        private CommunityEntity community;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "author_user_id", nullable = false)
        private UserEntity author;
        @Column(nullable = false, length = 180)
        private String title;
        @Column(nullable = false, length = 1200)
        private String content;
        @Column(name = "likes_count", nullable = false) @Builder.Default
        private Integer likesCount = 0;
        @Column(nullable = false) @Builder.Default
        private Boolean flagged = false;
        @CreationTimestamp @Column(name = "created_at", nullable = false, updatable = false)
        private LocalDateTime createdAt;
    }

    @Entity(name = "PostCommentEntity")
    @Table(name = "post_comments")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class PostCommentEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "post_id", nullable = false)
        private CommunityPostEntity post;
        @Column(name = "author_name", nullable = false, length = 120)
        private String authorName;
        @Column(name = "comment_text", nullable = false, length = 600)
        private String commentText;
        @CreationTimestamp @Column(name = "created_at", nullable = false, updatable = false)
        private LocalDateTime createdAt;
    }

    @Entity(name = "PostReactionEntity")
    @Table(name = "post_reactions", uniqueConstraints = @UniqueConstraint(name = "uk_post_user_react", columnNames = {"post_id", "user_id"}))
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class PostReactionEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "post_id", nullable = false)
        private CommunityPostEntity post;
        @ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "user_id", nullable = false)
        private UserEntity user;
        @Column(name = "reaction_type", nullable = false, length = 30)
        private String reactionType;
    }

    @Entity(name = "MessageEntity")
    @Table(name = "messages")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public static class MessageEntity {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @Column(name = "channel_type", nullable = false, length = 30)
        private String channelType;
        @Column(name = "channel_id", nullable = false)
        private Long channelId;
        @Column(name = "sender_name", nullable = false, length = 120)
        private String senderName;
        @Column(name = "sender_email", nullable = false, length = 150)
        private String senderEmail;
        @Column(nullable = false, length = 800)
        private String body;
        @CreationTimestamp @Column(name = "sent_at", nullable = false, updatable = false)
        private LocalDateTime sentAt;
    }
}

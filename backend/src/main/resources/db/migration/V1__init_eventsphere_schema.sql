-- EVENTSPHERE Enterprise Event & Community Management Platform - MySQL 8 Relational Schema

CREATE TABLE roles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(40) NOT NULL UNIQUE,
    description VARCHAR(255)
);

CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(120) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    email_verified BOOLEAN NOT NULL DEFAULT TRUE,
    reset_token VARCHAR(100),
    reset_token_expiry DATETIME NULL,
    created_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL,
    INDEX idx_es_users_email (email)
);

CREATE TABLE user_roles (
    user_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,
    PRIMARY KEY (user_id, role_id),
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (role_id) REFERENCES roles(id)
);

CREATE TABLE user_profiles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL UNIQUE,
    organization_name VARCHAR(150),
    bio VARCHAR(400),
    phone VARCHAR(30),
    city VARCHAR(80),
    FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE organizations (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(40) NOT NULL UNIQUE,
    name VARCHAR(150) NOT NULL,
    description VARCHAR(400),
    verified BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE event_categories (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(40) NOT NULL UNIQUE,
    name VARCHAR(120) NOT NULL
);

CREATE TABLE events (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    version BIGINT DEFAULT 0,
    event_code VARCHAR(40) NOT NULL UNIQUE,
    title VARCHAR(180) NOT NULL,
    description VARCHAR(1000) NOT NULL,
    category_id BIGINT NOT NULL,
    organization_id BIGINT NULL,
    organizer_email VARCHAR(150) NOT NULL,
    start_date_time DATETIME NOT NULL,
    end_date_time DATETIME NOT NULL,
    registration_deadline DATETIME NOT NULL,
    max_attendees INT NOT NULL,
    featured BOOLEAN NOT NULL DEFAULT FALSE,
    trending BOOLEAN NOT NULL DEFAULT FALSE,
    visibility VARCHAR(30) NOT NULL DEFAULT 'PUBLIC',
    approval_status VARCHAR(30) NOT NULL DEFAULT 'PENDING_APPROVAL',
    created_at DATETIME NOT NULL,
    FOREIGN KEY (category_id) REFERENCES event_categories(id),
    FOREIGN KEY (organization_id) REFERENCES organizations(id)
);

CREATE TABLE event_schedules (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    event_id BIGINT NOT NULL,
    session_title VARCHAR(180) NOT NULL,
    speaker_name VARCHAR(120),
    start_time DATETIME NOT NULL,
    end_time DATETIME NOT NULL,
    FOREIGN KEY (event_id) REFERENCES events(id)
);

CREATE TABLE event_locations (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    event_id BIGINT NOT NULL UNIQUE,
    venue_name VARCHAR(150) NOT NULL,
    city VARCHAR(100) NOT NULL,
    mode VARCHAR(30) NOT NULL,
    meeting_url VARCHAR(255),
    FOREIGN KEY (event_id) REFERENCES events(id)
);

CREATE TABLE event_images (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    event_id BIGINT NOT NULL,
    image_url VARCHAR(300) NOT NULL,
    is_poster BOOLEAN NOT NULL DEFAULT TRUE,
    FOREIGN KEY (event_id) REFERENCES events(id)
);

CREATE TABLE ticket_types (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    version BIGINT DEFAULT 0,
    event_id BIGINT NOT NULL,
    tier_name VARCHAR(100) NOT NULL,
    price DECIMAL(19,2) NOT NULL,
    total_quantity INT NOT NULL,
    sold_quantity INT NOT NULL DEFAULT 0,
    FOREIGN KEY (event_id) REFERENCES events(id)
);

CREATE TABLE bookings (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    booking_code VARCHAR(50) NOT NULL UNIQUE,
    event_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    ticket_type_id BIGINT NOT NULL,
    quantity INT NOT NULL,
    registration_mode VARCHAR(30) NOT NULL,
    total_amount DECIMAL(19,2) NOT NULL,
    status VARCHAR(30) NOT NULL,
    created_at DATETIME NOT NULL,
    FOREIGN KEY (event_id) REFERENCES events(id),
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (ticket_type_id) REFERENCES ticket_types(id)
);

CREATE TABLE event_registrations (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    booking_id BIGINT NOT NULL,
    attendee_name VARCHAR(120) NOT NULL,
    attendee_email VARCHAR(150) NOT NULL,
    FOREIGN KEY (booking_id) REFERENCES bookings(id)
);

CREATE TABLE tickets (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    ticket_code VARCHAR(50) NOT NULL UNIQUE,
    qr_token VARCHAR(120) NOT NULL UNIQUE,
    booking_id BIGINT NOT NULL,
    event_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    checked_in BOOLEAN NOT NULL DEFAULT FALSE,
    issued_at DATETIME NOT NULL,
    FOREIGN KEY (booking_id) REFERENCES bookings(id),
    FOREIGN KEY (event_id) REFERENCES events(id),
    FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE payments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    payment_ref VARCHAR(60) NOT NULL UNIQUE,
    idempotency_key VARCHAR(80) NOT NULL UNIQUE,
    booking_id BIGINT NOT NULL,
    amount DECIMAL(19,2) NOT NULL,
    provider VARCHAR(40) NOT NULL,
    status VARCHAR(30) NOT NULL,
    paid_at DATETIME NOT NULL,
    FOREIGN KEY (booking_id) REFERENCES bookings(id)
);

CREATE TABLE refunds (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    refund_ref VARCHAR(60) NOT NULL UNIQUE,
    payment_id BIGINT NOT NULL,
    amount DECIMAL(19,2) NOT NULL,
    reason VARCHAR(300) NOT NULL,
    status VARCHAR(30) NOT NULL,
    processed_at DATETIME NOT NULL,
    FOREIGN KEY (payment_id) REFERENCES payments(id)
);

CREATE TABLE qr_checkins (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    ticket_id BIGINT NOT NULL UNIQUE,
    event_id BIGINT NOT NULL,
    verified_by VARCHAR(150) NOT NULL,
    checkin_method VARCHAR(30) NOT NULL,
    checked_in_at DATETIME NOT NULL,
    FOREIGN KEY (ticket_id) REFERENCES tickets(id),
    FOREIGN KEY (event_id) REFERENCES events(id)
);

CREATE TABLE communities (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    slug VARCHAR(60) NOT NULL UNIQUE,
    name VARCHAR(150) NOT NULL,
    description VARCHAR(500) NOT NULL,
    visibility VARCHAR(30) NOT NULL,
    admin_email VARCHAR(150) NOT NULL,
    created_at DATETIME NOT NULL
);

CREATE TABLE community_members (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    community_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    status VARCHAR(30) NOT NULL,
    joined_at DATETIME NOT NULL,
    UNIQUE KEY uk_comm_member (community_id, user_id),
    FOREIGN KEY (community_id) REFERENCES communities(id),
    FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE community_posts (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    community_id BIGINT NOT NULL,
    author_user_id BIGINT NOT NULL,
    title VARCHAR(180) NOT NULL,
    content VARCHAR(1200) NOT NULL,
    likes_count INT NOT NULL DEFAULT 0,
    flagged BOOLEAN NOT NULL DEFAULT FALSE,
    created_at DATETIME NOT NULL,
    FOREIGN KEY (community_id) REFERENCES communities(id),
    FOREIGN KEY (author_user_id) REFERENCES users(id)
);

CREATE TABLE post_comments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    post_id BIGINT NOT NULL,
    author_name VARCHAR(120) NOT NULL,
    comment_text VARCHAR(600) NOT NULL,
    created_at DATETIME NOT NULL,
    FOREIGN KEY (post_id) REFERENCES community_posts(id)
);

CREATE TABLE post_reactions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    post_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    reaction_type VARCHAR(30) NOT NULL,
    UNIQUE KEY uk_post_user_react (post_id, user_id),
    FOREIGN KEY (post_id) REFERENCES community_posts(id),
    FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE volunteer_applications (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    event_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    skills VARCHAR(300) NOT NULL,
    status VARCHAR(30) NOT NULL,
    applied_at DATETIME NOT NULL,
    FOREIGN KEY (event_id) REFERENCES events(id),
    FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE volunteer_assignments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    event_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    team_name VARCHAR(100) NOT NULL,
    responsibility VARCHAR(300) NOT NULL,
    attended BOOLEAN NOT NULL DEFAULT FALSE,
    FOREIGN KEY (event_id) REFERENCES events(id),
    FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE volunteer_tasks (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    event_id BIGINT NOT NULL,
    assignee_user_id BIGINT NOT NULL,
    title VARCHAR(180) NOT NULL,
    status VARCHAR(30) NOT NULL,
    due_date DATETIME,
    FOREIGN KEY (event_id) REFERENCES events(id),
    FOREIGN KEY (assignee_user_id) REFERENCES users(id)
);

CREATE TABLE certificates (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    verification_code VARCHAR(60) NOT NULL UNIQUE,
    user_id BIGINT NOT NULL,
    event_id BIGINT NULL,
    certificate_type VARCHAR(50) NOT NULL,
    title VARCHAR(200) NOT NULL,
    issued_at DATETIME NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE notifications (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    title VARCHAR(180) NOT NULL,
    message VARCHAR(400) NOT NULL,
    category VARCHAR(40) NOT NULL,
    is_read BOOLEAN NOT NULL DEFAULT FALSE,
    created_at DATETIME NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE messages (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    channel_type VARCHAR(30) NOT NULL,
    channel_id BIGINT NOT NULL,
    sender_name VARCHAR(120) NOT NULL,
    sender_email VARCHAR(150) NOT NULL,
    body VARCHAR(800) NOT NULL,
    sent_at DATETIME NOT NULL
);

CREATE TABLE event_reports (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    event_id BIGINT NOT NULL,
    reporter_email VARCHAR(150) NOT NULL,
    reason VARCHAR(400) NOT NULL,
    status VARCHAR(30) NOT NULL,
    created_at DATETIME NOT NULL,
    FOREIGN KEY (event_id) REFERENCES events(id)
);

CREATE TABLE community_reports (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    community_id BIGINT NOT NULL,
    post_id BIGINT NULL,
    reporter_email VARCHAR(150) NOT NULL,
    reason VARCHAR(400) NOT NULL,
    status VARCHAR(30) NOT NULL,
    created_at DATETIME NOT NULL,
    FOREIGN KEY (community_id) REFERENCES communities(id)
);

CREATE TABLE announcements (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(180) NOT NULL,
    content VARCHAR(600) NOT NULL,
    created_by VARCHAR(150) NOT NULL,
    created_at DATETIME NOT NULL
);

CREATE TABLE audit_logs (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    actor_username VARCHAR(150) NOT NULL,
    action VARCHAR(80) NOT NULL,
    entity_type VARCHAR(80) NOT NULL,
    entity_id VARCHAR(80),
    details VARCHAR(400),
    ip_address VARCHAR(64),
    created_at DATETIME NOT NULL
);

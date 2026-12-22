package com.eventsphere.config;

import com.eventsphere.entity.CommunityMessagingEntities.*;
import com.eventsphere.entity.CoreIdentityEventEntities.*;
import com.eventsphere.entity.TicketingPaymentEntities.*;
import com.eventsphere.entity.VolunteerCertModerationEntities.*;
import com.eventsphere.enums.*;
import com.eventsphere.repository.EventSphereRepositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Component
@RequiredArgsConstructor
public class EventSphereDataSeeder implements CommandLineRunner {
    private final RoleRepo roleRepo;
    private final UserRepo userRepo;
    private final UserProfileRepo profileRepo;
    private final OrganizationRepo orgRepo;
    private final EventCategoryRepo catRepo;
    private final EventRepo eventRepo;
    private final EventScheduleRepo scheduleRepo;
    private final EventLocationRepo locRepo;
    private final TicketTypeRepo tierRepo;
    private final BookingRepo bookingRepo;
    private final TicketRepo ticketRepo;
    private final PaymentRepo paymentRepo;
    private final CommunityRepo commRepo;
    private final CommunityMemberRepo memberRepo;
    private final CommunityPostRepo postRepo;
    private final MessageRepo msgRepo;
    private final VolunteerApplicationRepo volAppRepo;
    private final VolunteerTaskRepo taskRepo;
    private final CertificateRepo certRepo;
    private final NotificationRepo notifRepo;
    private final AnnouncementRepo annRepo;
    private final AuditLogRepo auditRepo;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(String... args) {
        if (roleRepo.count() > 0) return;

        Map<RoleType, RoleEntity> roles = new EnumMap<>(RoleType.class);
        for (RoleType rt : RoleType.values()) {
            roles.put(rt, roleRepo.save(RoleEntity.builder().name(rt).description("EventSphere " + rt.name()).build()));
        }

        String hash = passwordEncoder.encode("EventSphere@1234");
        UserEntity admin = saveUser("Super Admin", "superadmin@eventsphere.demo", hash, roles.get(RoleType.SUPER_ADMIN), "EventSphere HQ", "Bengaluru");
        UserEntity organizer = saveUser("Neha Kapoor", "organizer@eventsphere.demo", hash, roles.get(RoleType.EVENT_ORGANIZER), "TechNova Club", "Bengaluru");
        UserEntity commAdmin = saveUser("Siddharth Nair", "community@eventsphere.demo", hash, roles.get(RoleType.COMMUNITY_ADMIN), "OpenSource Guild", "Hyderabad");
        UserEntity student = saveUser("Ananya Verma", "student@eventsphere.demo", hash, roles.get(RoleType.STUDENT_MEMBER), "NIT Campus", "Pune");
        UserEntity volunteer = saveUser("Rahul Mehta", "volunteer@eventsphere.demo", hash, roles.get(RoleType.VOLUNTEER), "NSS Student Crew", "Pune");
        UserEntity staff = saveUser("Priya Iyer", "staff@eventsphere.demo", hash, roles.get(RoleType.EVENT_STAFF), "Gate Ops Team", "Bengaluru");

        OrganizationEntity org = orgRepo.save(OrganizationEntity.builder().code("ORG-CAMPUS").name("National Tech & Cultural Union").description("Inter-college hackathon, symposium, and student clubs coalition.").build());

        String[][] catSeed = {
            {"TECH", "Technical Events"}, {"HACK", "Hackathons"}, {"WORKSHOP", "Workshops"},
            {"CULTURAL", "Cultural Events"}, {"SPORTS", "Sports"}, {"CONF", "Conferences"},
            {"WEBINAR", "Webinars"}, {"COMP", "Competitions"}, {"CAREER", "Career Fairs"}, {"FEST", "College Festivals"}
        };
        List<EventCategoryEntity> cats = Arrays.stream(catSeed)
            .map(c -> catRepo.save(EventCategoryEntity.builder().code(c[0]).name(c[1]).build())).toList();

        // Seed 6 Events (5 PUBLISHED + 1 PENDING_APPROVAL for moderation/approval workflow demo)
        EventEntity ev1 = seedEvent("ES-HACK-26", "National AI & Cloud Hackathon 2026", "36-hour collegiate build sprint with industry mentorship and sandbox APIs.", cats.get(1), org, organizer.getEmail(), 10, 500, true, true, EventApprovalStatus.PUBLISHED, "Main Auditorium", "Bengaluru", "HYBRID", "Standard Pass", BigDecimal.ZERO, 300);
        EventEntity ev2 = seedEvent("ES-SPRING-26", "Enterprise Spring Boot & Microservices Bootcamp", "Hands-on REST, JWT, and MySQL architecture workshop.", cats.get(2), org, organizer.getEmail(), 15, 200, true, true, EventApprovalStatus.PUBLISHED, "Lab Block 3", "Pune", "OFFLINE", "VIP Workshop Seat", BigDecimal.valueOf(29.00), 100);
        EventEntity ev3 = seedEvent("ES-CAREER-26", "Annual Campus Placement & Engineering Fair", "Connect with 40+ hiring partners and technical interview panels.", cats.get(8), org, organizer.getEmail(), 20, 800, true, false, EventApprovalStatus.PUBLISHED, "Convention Center", "Hyderabad", "OFFLINE", "Student Entry", BigDecimal.ZERO, 500);
        EventEntity ev4 = seedEvent("ES-FEST-26", "Spectrum Cultural & Music Fest", "Evening showcase of college bands, theatre, and community arts.", cats.get(3), org, organizer.getEmail(), 25, 1000, false, true, EventApprovalStatus.PUBLISHED, "Open Amphitheatre", "Bengaluru", "OFFLINE", "General Admission", BigDecimal.valueOf(15.00), 600);
        EventEntity ev5 = seedEvent("ES-CONF-26", "Future Systems Architecture Conference", "Keynotes from principal cloud architects and university researchers.", cats.get(5), org, organizer.getEmail(), 30, 300, false, false, EventApprovalStatus.PUBLISHED, "Online Stream + Hall B", "Virtual", "HYBRID", "Early Bird Pass", BigDecimal.valueOf(19.00), 250);
        seedEvent("ES-PEND-26", "Robotics & Embedded Systems Expo (Pending Admin Approval)", "Student prototype exhibition awaiting Super Admin publish approval.", cats.get(0), org, organizer.getEmail(), 35, 150, false, false, EventApprovalStatus.PENDING_APPROVAL, "Innovation Hub", "Pune", "OFFLINE", "Exhibitor Pass", BigDecimal.ZERO, 150);

        // Pre-seed one booking & opaque QR ticket for Student so QR wallet + gate scanner can be tested immediately!
        TicketTypeEntity ev1Tier = tierRepo.findByEventId(ev1.getId()).get(0);
        ev1Tier.setSoldQuantity(1);
        tierRepo.save(ev1Tier);
        BookingEntity bk = bookingRepo.save(BookingEntity.builder().bookingCode("BK-DEMO01").event(ev1).user(student).ticketType(ev1Tier).quantity(1).registrationMode("INDIVIDUAL").totalAmount(BigDecimal.ZERO).status(BookingStatus.CONFIRMED).build());
        paymentRepo.save(PaymentEntity.builder().paymentRef("PAY-DEMO01").idempotencyKey("IDEM-DEMO-001").booking(bk).amount(BigDecimal.ZERO).provider("SANDBOX_PAY").status(PaymentStatus.SUCCEEDED).build());
        TicketEntity tkt = ticketRepo.save(TicketEntity.builder().ticketCode("TKT-DEMO001").qrToken("QR-SEED-9A7F2C81B4D0E531F").booking(bk).event(ev1).user(student).checkedIn(false).build());

        // Communities, Posts & Real-time Messages
        CommunityEntity c1 = commRepo.save(CommunityEntity.builder().slug("java-architects-club").name("Campus Java & Cloud Guild").description("Weekly system design discussions, Spring Boot labs, and mock interviews.").visibility("PUBLIC").adminEmail(commAdmin.getEmail()).build());
        CommunityEntity c2 = commRepo.save(CommunityEntity.builder().slug("hackathon-builders").name("Hackathon & Builders Collective").description("Team formation, project showcases, and rapid prototyping resources.").visibility("PUBLIC").adminEmail(commAdmin.getEmail()).build());
        memberRepo.save(CommunityMemberEntity.builder().community(c1).user(student).status("APPROVED").build());
        memberRepo.save(CommunityMemberEntity.builder().community(c2).user(student).status("APPROVED").build());
        postRepo.save(CommunityPostEntity.builder().community(c1).author(commAdmin).title("Welcome to Campus Java & Cloud Guild").content("Drop your Spring Boot questions and team pitch ideas ahead of Hackathon 2026!").likesCount(14).build());
        msgRepo.save(MessageEntity.builder().channelType("COMMUNITY").channelId(c1.getId()).senderName(commAdmin.getFullName()).senderEmail(commAdmin.getEmail()).body("Live discussion channel is open for Hackathon 2026 teams!").build());

        // Volunteers, Tasks & Certificates
        volAppRepo.save(VolunteerApplicationEntity.builder().event(ev1).user(volunteer).skills("Registration Desk, Crowd Flow, Audio Support").status("APPROVED").build());
        taskRepo.save(VolunteerTaskEntity.builder().event(ev1).assignee(volunteer).title("Manage Main Auditorium Gate QR Check-in").status("IN_PROGRESS").dueDate(LocalDateTime.now().plusDays(9)).build());
        certRepo.save(CertificateEntity.builder().verificationCode("CERT-WORKSHOP-01").user(student).eventId(ev2.getId()).certificateType(CertificateType.WORKSHOP_COMPLETION).title("Completion Certificate — Cloud Architecture Primer").build());

        notifRepo.save(NotificationEntity.builder().user(student).title("QR Ticket Issued (" + tkt.getTicketCode() + ")").message("Your opaque QR ticket for National AI & Cloud Hackathon 2026 is ready.").category("BOOKING").build());
        annRepo.save(AnnouncementEntity.builder().title("Spring 2026 Event Approvals & Volunteer Signups Open").content("Organizers can submit events for admin approval and volunteers can apply directly from the Volunteer Portal.").createdBy(admin.getEmail()).build());
        auditRepo.save(AuditLogEntity.builder().actorUsername("system@eventsphere.demo").action("INITIAL_SEED").entityType("SYSTEM").entityId("EVENTSPHERE").details("Seeded 6 roles, 6 events, opaque QR ticket, 2 communities & volunteer tasks").ipAddress("127.0.0.1").build());
        System.out.println("[EventSphere Seed] Seeded 6 role accounts, 10 categories, 6 events, communities, volunteer tasks, and opaque QR ticket.");
    }

    private UserEntity saveUser(String name, String email, String hash, RoleEntity role, String org, String city) {
        UserEntity u = userRepo.save(UserEntity.builder().fullName(name).email(email).passwordHash(hash).active(true).emailVerified(true).roles(Set.of(role)).build());
        profileRepo.save(UserProfileEntity.builder().user(u).organizationName(org).city(city).build());
        return u;
    }

    private EventEntity seedEvent(String code, String title, String desc, EventCategoryEntity cat, OrganizationEntity org, String orgEmail, int daysAhead, int max, boolean feat, boolean trend, EventApprovalStatus status, String venue, String city, String mode, String tierName, BigDecimal price, int qty) {
        EventEntity e = eventRepo.save(EventEntity.builder()
            .eventCode(code).title(title).description(desc).category(cat).organization(org).organizerEmail(orgEmail)
            .startDateTime(LocalDateTime.now().plusDays(daysAhead)).endDateTime(LocalDateTime.now().plusDays(daysAhead + 1))
            .registrationDeadline(LocalDateTime.now().plusDays(daysAhead - 1)).maxAttendees(max)
            .featured(feat).trending(trend).approvalStatus(status).build());
        locRepo.save(EventLocationEntity.builder().event(e).venueName(venue).city(city).mode(mode).build());
        scheduleRepo.save(EventScheduleEntity.builder().event(e).sessionTitle("Opening Keynote & Kickoff").speakerName("Program Chair").startTime(e.getStartDateTime()).endTime(e.getStartDateTime().plusHours(2)).build());
        tierRepo.save(TicketTypeEntity.builder().event(e).tierName(tierName).price(price).totalQuantity(qty).soldQuantity(0).build());
        return e;
    }
}

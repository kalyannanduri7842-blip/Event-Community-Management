# EVENTSPHERE — Enterprise Smart Event & Community Management Platform

Production-style full-stack **Event Discovery, Ticket Booking, Opaque QR Attendance, Community Discussion, Volunteer Operations, Sandbox Payments & Certificate Verification Platform** built with **Java 17+ / Spring Boot 3.4**, **Spring WebSocket**, **Spring Security + JWT**, **MySQL 8 / H2**, and **React 18 + TypeScript + Redux Toolkit + Material UI + Recharts**.

## Ports & Endpoints
- **Frontend SPA (`5189`):** `http://localhost:5189`
- **Backend REST API (`8101`):** `http://localhost:8101/api/v1`
- **WebSocket Broker:** `ws://localhost:8101/ws-eventsphere`
- **Swagger / OpenAPI:** `http://localhost:8101/swagger-ui.html`
- **Database:** Embedded MySQL-mode H2 by default; MySQL `8.0` via `--spring.profiles.active=mysql` or `deployment/docker-compose.yml` (`3311`).

## 6 Role-Based Demo Accounts (Password: `EventSphere@1234`)
| Role | Email | Key Workflows |
| :--- | :--- | :--- |
| `SUPER_ADMIN` | `superadmin@eventsphere.demo` | Approve events, moderation queue, users/permissions, global analytics & audit logs |
| `EVENT_ORGANIZER` | `organizer@eventsphere.demo` | Create/publish events, ticket tiers, revenue & attendance analytics, CSV exports |
| `COMMUNITY_ADMIN` | `community@eventsphere.demo` | Create/moderate communities, approve memberships, announcements & broadcasts |
| `STUDENT_MEMBER` | `student@eventsphere.demo` | Discover events, book free/paid tickets, QR wallet, certificates & communities |
| `VOLUNTEER` | `volunteer@eventsphere.demo` | Volunteer applications, assigned shifts/tasks, task updates & certificates |
| `EVENT_STAFF` | `staff@eventsphere.demo` | QR ticket check-in scanner, duplicate entry blocking & attendance CSV |

## Quick Start
```bash
cd backend && mvn test && mvn spring-boot:run
cd frontend && npm install && npm test && npm run dev
```

## Docker Compose
```bash
docker compose -f deployment/docker-compose.yml up --build
```

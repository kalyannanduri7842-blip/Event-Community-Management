# EVENTSPHERE Relational Database ER Diagram

```mermaid
erDiagram
    USERS ||--o{ USER_ROLES : grants
    ROLES ||--o{ USER_ROLES : defines
    USERS ||--|| USER_PROFILES : owns
    ORGANIZATIONS ||--o{ EVENTS : hosts
    EVENT_CATEGORIES ||--o{ EVENTS : classifies
    EVENTS ||--o{ EVENT_SCHEDULES : defines
    EVENTS ||--o{ EVENT_LOCATIONS : maps
    EVENTS ||--o{ EVENT_IMAGES : displays
    EVENTS ||--o{ TICKET_TYPES : prices
    USERS ||--o{ BOOKINGS : places
    EVENTS ||--o{ BOOKINGS : tracks
    BOOKINGS ||--o{ TICKETS : issues
    TICKETS ||--|| QR_CHECKINS : validates
    BOOKINGS ||--o{ PAYMENTS : settles
    PAYMENTS ||--o{ REFUNDS : reverses
    COMMUNITIES ||--o{ COMMUNITY_MEMBERS : enrolls
    COMMUNITIES ||--o{ COMMUNITY_POSTS : publishes
    COMMUNITY_POSTS ||--o{ POST_COMMENTS : receives
    EVENTS ||--o{ VOLUNTEER_APPLICATIONS : recruits
    EVENTS ||--o{ VOLUNTEER_ASSIGNMENTS : assigns
    EVENTS ||--o{ VOLUNTEER_TASKS : tracks
    USERS ||--o{ CERTIFICATES : earns
    USERS ||--o{ NOTIFICATIONS : receives
    USERS ||--o{ MESSAGES : exchanges
```

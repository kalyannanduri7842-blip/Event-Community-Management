# EVENTSPHERE System Architecture

```mermaid
flowchart LR
    UI["React 18 TypeScript + Redux Toolkit + MUI (:5189)"] -->|"REST /api/v1 + JWT"| SEC["Spring Security + RateLimiter + JwtAuthFilter"]
    UI -.->|"STOMP WebSocket /ws-eventsphere"| WS["Spring Messaging Broker (/topic/*)"]
    SEC --> CTRL["Versioned REST Controllers"]
    CTRL --> SVC["@Transactional Event, Ticket, Payment, Community & Volunteer Services"]
    SVC --> REPO["32 Spring Data JPA Repositories + @Version Optimistic Locking"]
    REPO --> DB[("MySQL 8 / H2 MySQL Mode")]
```

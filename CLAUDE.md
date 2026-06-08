# FinFlow — Project Context for Claude Code

## About the Developer
- **Name:** Mehmet Yağız
- **Current role:** Mobile Application Developer (Flutter)
- **Goal:** Transition to Full Stack Development
- **Portfolio domain:** Finance

---

## Project: FinFlow — Personal Finance & Investment Tracker

A microservices-based full stack application to demonstrate expertise in Java Spring Boot, Kafka, RabbitMQ, PostgreSQL, and MongoDB.

---

## Architecture

```
[React / Next.js Frontend]
        ↓
[API Gateway — Spring Boot]
        ↓
  ┌─────────────────────────────────────┐
  │         Microservices               │
  │  - User Service (Auth/Profiles)     │
  │  - Account Service (Balances)       │
  │  - Transaction Service              │
  │  - Notification Service             │
  │  - Analytics / Reporting Service    │
  └─────────────────────────────────────┘
        ↓               ↓
   [Kafka]          [RabbitMQ]
   (event streaming) (task queues)
        ↓               ↓
   [PostgreSQL]    [MongoDB]
   (transactional)  (analytics/logs)
```

---

## Technology Decisions

| Technology | Role |
|---|---|
| Spring Boot | Each microservice — REST APIs, security, business logic |
| Kafka | Real-time transaction event streaming between services |
| RabbitMQ | Task queues for notifications (email/SMS alerts) |
| PostgreSQL | Users, accounts, transactions — relational, ACID-compliant |
| MongoDB | Spending analytics, audit logs — flexible schema |
| React/Next.js | Frontend dashboard |

### Kafka vs RabbitMQ rationale
- **Kafka** → Transaction events. Multiple services consume the same events independently (analytics, fraud detection, audit). High throughput, event replay supported.
- **RabbitMQ** → Notification tasks. Each job processed once by a single consumer (send email/SMS). Classic work queue pattern.

---

## Microservices

### 1. User Service
- Registration, login, JWT authentication
- Spring Security + PostgreSQL

### 2. Account Service
- Bank accounts, balances, currency management
- PostgreSQL

### 3. Transaction Service
- Record income / expense / transfers
- On each transaction → publishes event to **Kafka**
- PostgreSQL

### 4. Notification Service
- Subscribes to **RabbitMQ** queue
- Sends alerts: balance below threshold, large transaction detected

### 5. Analytics Service
- Consumes Kafka events
- Stores aggregated data in **MongoDB**
- Provides: monthly spending by category, income vs expense charts

---

## Infrastructure — Docker Compose (Option B: Kafka + ZooKeeper)

> Decision: Using ZooKeeper-based Kafka (not KRaft) for broader tutorial support during development.

**Useful commands:**
```bash
docker compose up -d       # Start all services
docker compose ps          # Check status
docker compose stop        # Stop without losing data
docker compose down -v     # Stop and delete everything including volumes
```

**RabbitMQ Management UI:** http://localhost:15672 (admin / secret)

---

## Suggested Build Order

1. **Week 1–2** — Spring Boot multi-module project skeleton + Docker Compose
2. **Week 3–4** — User Service + Account Service (JWT, REST, PostgreSQL)
3. **Week 5–6** — Transaction Service + Kafka integration
4. **Week 7** — Notification Service + RabbitMQ integration
5. **Week 8** — Analytics Service (Kafka → MongoDB)
6. **Week 9–10** — React/Next.js frontend dashboard
7. **Week 11–12** — Polish: full Docker Compose, README, GitHub Actions CI/CD

---

## Current Status
- Docker Compose infrastructure is set up and committed to GitHub
- Next step: Create the Spring Boot multi-module Maven project structure

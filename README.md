# Airline Booking Application

A comprehensive full-stack web application for reserving flights. Built with a monolithic Java Spring Boot backend and a dynamic React frontend, securely handling user authentication, flight searches, and booking management.

---

## 🏗️ Architecture

The application follows a standard client-server architecture with a REST API backend.

```mermaid
graph TD
    subgraph Client["Frontend Layer (React 19)"]
        UI["User Interface Components"]
        API_JS["Axios API Client"]
        Routes["React Router (Auth Guards)"]
    end

    subgraph Server["Backend Layer (Spring Boot 3.4.3 + Java 17)"]
        Controllers["REST Controllers"]
        Services["Business Logic (Services)"]
        Security["JWT Spring Security Filter"]
        Repos["Spring Data JPA Repositories"]
        Email["JavaMailSender"]
    end

    subgraph Database["Data Layer (MySQL)"]
        Tables[("pavan_airlines Schema")]
    end

    UI --> API_JS
    API_JS -- "HTTP Request + JWT" --> Security
    Security -- Validated --> Controllers
    Controllers --> Services
    Services --> Repos
    Services --> Email
    Repos -- "Hibernate ORM" --> Tables
    Email -- "SMTP" --> UserEmail["User Email Inbox"]
    
    classDef client fill:#d4edda,stroke:#28a745,stroke-width:2px;
    classDef server fill:#cce5ff,stroke:#007bff,stroke-width:2px;
    classDef db fill:#fff3cd,stroke:#ffc107,stroke-width:2px;
    
    class Client client;
    class Server server;
    class Database db;
```

---

## 📊 Entity Relationship (UML Context)

The database revolves around Users, Flights, Airports, and Bookings.

```mermaid
erDiagram
    USER ||--o{ BOOKING : "places"
    USER ||--o{ FLIGHT : "assigned_to (Pilot)"
    USER {
        bigint id PK
        string email
        string password
        string name
        string phone_number
    }
    
    ROLE ||--o{ USER : "has"
    ROLE {
        bigint id PK
        string role_name
    }

    FLIGHT ||--o{ BOOKING : "contains"
    FLIGHT {
        bigint id PK
        string flight_number
        string status
        datetime departure_time
        datetime arrival_time
        decimal base_price
    }

    AIRPORT ||--o{ FLIGHT : "departs_from"
    AIRPORT ||--o{ FLIGHT : "arrives_at"
    AIRPORT {
        bigint id PK
        string iata_code
        string name
        string city
        string country
    }

    BOOKING ||--o{ PASSENGER : "includes"
    BOOKING {
        bigint id PK
        string booking_reference
        string status
        datetime booking_date
    }

    PASSENGER {
        bigint id PK
        string first_name
        string last_name
        string document_number
        string passenger_type
    }
```

---

## 🔄 Core Workflows

### 1. User Registration & Authentication Workflow

```mermaid
sequenceDiagram
    actor User
    participant Frontend as React UI
    participant Backend as Spring Boot API
    participant DB as MySQL DB
    participant Mail as SMTP Service

    User->>Frontend: Submit Registration Form
    Frontend->>Backend: POST /api/auth/register
    Backend->>Backend: Hash Password (BCrypt)
    Backend->>DB: Save User Entity
    Backend->>Mail: Send html Welcome Email
    Mail-->>User: Email Delivered
    Backend-->>Frontend: 201 Created (Success)
    User->>Frontend: Submit Login Credentials
    Frontend->>Backend: POST /api/auth/login
    Backend->>DB: Verify Credentials
    Backend-->>Frontend: 200 OK + JWT Token
    Frontend->>Frontend: Store JWT in LocalStorage
```

### 2. Flight Search & Booking Workflow

```mermaid
sequenceDiagram
    actor Customer
    participant UI as React Frontend
    participant API as Backend REST API
    participant DB as Database

    Customer->>UI: Select From/To & Date
    UI->>API: GET /api/flights/search
    API->>DB: Query JPA Repository
    DB-->>API: List of Flights
    API-->>UI: Returning Flight DTOs
    Customer->>UI: Select Flight & Add Passengers
    UI->>API: POST /api/bookings (with JWT)
    API->>API: Validate Token & Roles
    API->>DB: Create Booking & Passengers
    DB-->>API: Booking Confirmed (Ref#)
    API-->>UI: 200 OK + Confirmation Details
    UI->>Customer: Display Ticket UI
```

---

## 🛠️ Technology Stack

| Scope      | Technologies                                                                 |
|------------|------------------------------------------------------------------------------|
| **Frontend** | React 19, React Router Dom, Axios, CSS3                                    |
| **Backend**  | Java 17, Spring Boot 3.4.3, Spring Security, JWT (jjwt 0.12.6)             |
| **Database** | MySQL, Hibernate / Spring Data JPA                                           |
| **Tools**    | Maven, Lombok, ModelMapper, Spring Mail, Thymeleaf                         |

---

## 🚀 How to Run Locally

### Prerequisites
- **Java 17**
- **Node.js** (v18+)
- **MySQL Server** (running on default port 3306)

### 1. Database Setup
Ensure MySQL is running and create the schema:
```sql
CREATE DATABASE pavan_airlines;
```
*(Verify credentials in `backend/src/main/resources/application.properties` match your local MySQL configuration).*

### 2. Start Backend
Run the Spring Boot application using the provided Maven wrapper:
```bash
cd backend
./mvnw spring-boot:run
```
*API will be available at `http://localhost:8082`*

### 3. Start Frontend
Install dependencies and run the React development server:
```bash
cd frontend
npm install
npm start
```
*UI will be available at `http://localhost:3000`*

# Equipment Rental Management Platform

Full-stack equipment rental application built from the starter project in the supplied ZIP. The original Vue landing page and login design have been retained and extended with a working API and database layer.

## Technology
- **Frontend:** Vue 3, TypeScript, Vue Router, Vite
- **Backend:** Java 17, Spring Boot 3.4, Spring Security, REST API, Maven
- **Database:** PostgreSQL 16, Spring Data JPA / Hibernate
- **Authentication:** BCrypt password hashing and JWT bearer tokens

## Features implemented
- Public equipment catalogue with text search and category filter.
- Customer registration and login.
- JWT-protected customer dashboard and booking history.
- Equipment booking requests with date validation, overlap checks and automatic total calculation.
- Customer booking cancellation.
- Admin dashboard with equipment/customer/booking counts.
- Admin equipment creation and deletion.
- Admin booking status management (Pending, Confirmed, Active, Completed, Cancelled).
- Starter equipment is inserted automatically when the database is empty.
- Optional administrator account bootstrap through environment variables.

> This is a working academic-project MVP. Payments, email notifications, image uploads, pagination, production deployment hardening and automated integration tests are not included. The booking flow records a rental request; it does not process real payments.

## Requirements
- Java 17 or newer
- Maven 3.9+
- Node.js 20.19+ or 22.12+
- Docker Desktop (recommended for PostgreSQL) or a local PostgreSQL 16 server

## Run the project

### 1. Start PostgreSQL
From the project root:

```bash
docker compose up -d postgres
```

This creates database `equipment_rental` with username `postgres` and password `postgres` on port `5432`.

### 2. Start the Spring Boot backend
Open a terminal:

```bash
cd backend
```

Copy `.env.example` values into your terminal environment or configure them in your IDE Run Configuration. For PowerShell, for example:

```powershell
$env:DB_URL="jdbc:postgresql://localhost:5432/equipment_rental"
$env:DB_USERNAME="postgres"
$env:DB_PASSWORD="postgres"
$env:FRONTEND_URL="http://localhost:5173"
$env:ADMIN_EMAIL="admin@example.com"
$env:ADMIN_PASSWORD="ChangeThisAdminPassword123"
$env:JWT_SECRET="replace-with-a-random-secret-at-least-32-characters-long"
```

Then run:

```bash
mvn spring-boot:run
```

Backend API: `http://localhost:8080/api`

The optional admin account is created only if `ADMIN_EMAIL` and `ADMIN_PASSWORD` are set and that email does not already exist. Change the example password before using the application. Public registration always creates a CUSTOMER account; users cannot choose their own ADMIN role.

### 3. Start the Vue frontend
Open another terminal:

```bash
cd frontend
npm install
npm run dev
```

Open the Vite URL, normally `http://localhost:5173`.

If the backend runs at another URL, create `frontend/.env` based on `.env.example` and set `VITE_API_URL` accordingly. Restart Vite after changing environment variables.

### 4. Build the frontend

```bash
cd frontend
npm run build
```

### 5. Build the backend JAR

```bash
cd backend
mvn clean package
```

## Main API endpoints

| Method | Endpoint | Access | Purpose |
|---|---|---|---|
| POST | `/api/auth/register` | Public | Register customer |
| POST | `/api/auth/login` | Public | Login and receive JWT |
| GET | `/api/equipment` | Public | List/search equipment |
| GET | `/api/equipment/{id}` | Public | Equipment details |
| POST | `/api/equipment` | Admin | Add equipment |
| PUT | `/api/equipment/{id}` | Admin | Update equipment |
| DELETE | `/api/equipment/{id}` | Admin | Delete equipment |
| POST | `/api/bookings` | Customer/Admin | Create booking request |
| GET | `/api/bookings/mine` | Authenticated | Current user's bookings |
| PATCH | `/api/bookings/{id}/cancel` | Owner | Cancel own booking |
| GET | `/api/admin/overview` | Admin | Dashboard statistics and bookings |
| PATCH | `/api/admin/bookings/{id}/status` | Admin | Change booking status |

All protected endpoints require `Authorization: Bearer <token>`.

## Database tables
- `users`: account details, BCrypt password hash and role.
- `equipment`: catalogue, category, daily rental price, availability and image URL.
- `bookings`: customer, equipment, rental dates, calculated total and status.

Hibernate creates/updates the schema automatically (`ddl-auto=update`) for development. For a production deployment, use Flyway/Liquibase migrations, a strong secret manager, HTTPS, backups and stricter operational configuration.

## Git note
The supplied archive included the original `.git` directory. It is intentionally not included in this delivery ZIP so that you can connect this completed project to your friend's GitHub repository without accidentally replacing its Git history. Extract this folder, review the changes, then commit and push from your existing clone if required.

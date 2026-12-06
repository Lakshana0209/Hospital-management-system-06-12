# MediCore — Hospital Management System

A full-stack hospital management system with a distinctive clinical dashboard UI.

## Stack
- Frontend: React + Vite + plain CSS
- Backend: Java 17+, Spring Boot 3.3.5, Spring Data JPA, Maven
- Database: MySQL 8+

## Features
- Dashboard with operational summary cards
- Patient registration and searchable patient directory
- Doctor directory and department information
- Appointment booking, status updates and filtering
- Billing records and payment status
- REST API with validation and CORS for local frontend development

## Prerequisites
- JDK 17 or later
- Maven or Maven Daemon (`mvnd`)
- Node.js 18+
- MySQL Server + MySQL Workbench

## 1. Create the database
Open MySQL Workbench and run:

```sql
CREATE DATABASE hospital_management_db;
```

## 2. Configure the backend
Open `backend/src/main/resources/application.properties`.

Set your MySQL username/password using environment variables, or edit the values locally:

```properties
spring.datasource.username=${DB_USERNAME:root}
spring.datasource.password=${DB_PASSWORD}
```

In PowerShell, before starting the backend:

```powershell
$env:DB_USERNAME="root"
$env:DB_PASSWORD="YOUR_MYSQL_PASSWORD"
```

## 3. Start backend
Open PowerShell in the `backend` folder:

```powershell
mvnd spring-boot:run
```

Or use Maven:

```powershell
mvn spring-boot:run
```

Backend: `http://localhost:8080`

## 4. Start frontend
Open another PowerShell in the `frontend` folder:

```powershell
npm install
npm run dev
```

Frontend: `http://localhost:5173`

## API endpoints
- `GET /api/dashboard`
- `GET /api/patients`
- `POST /api/patients`
- `GET /api/doctors`
- `GET /api/appointments`
- `POST /api/appointments`
- `PATCH /api/appointments/{id}/status`
- `GET /api/bills`
- `POST /api/bills`

## Notes
- The backend creates tables automatically with `spring.jpa.hibernate.ddl-auto=update`.
- Do not commit your real database password. The project uses `DB_PASSWORD` from the environment.

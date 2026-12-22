# VehicleRent frontend

React, TypeScript and Vite client for the existing VehicleRent Spring Boot API. API calls are centralized under `src/api`; responses use the backend's `{ success, message, data, timestamp }` envelope and bearer JWT.

## Start locally

1. Start PostgreSQL and the backend with the existing local profile and required `JWT_SECRET` (32+ bytes), e.g. from the repository root in PowerShell:

   ```powershell
   $env:SPRING_PROFILES_ACTIVE = "local"
   $env:JWT_SECRET = "replace-with-a-local-secret-at-least-32-bytes"
   .\mvnw.cmd spring-boot:run
   ```

2. In a second terminal:

   ```powershell
   cd D:\Projects\vehiclerent\frontend
   Copy-Item .env.example .env.local
   npm install
   npm run dev
   ```

3. Open [http://localhost:3000](http://localhost:3000). Vite is set to port 3000 because the existing backend CORS property allows `http://localhost:3000`. The API defaults to `http://localhost:8080/api`; override it with `VITE_API_BASE_URL` if needed. No backend files or CORS settings are changed by this frontend.

## Implemented areas

- Authentication, JWT persistence, authenticated profile loading, logout, 401 handling, protected routes and role-aware navigation.
- Role-scoped dashboard with live backend statistics and booking status chart.
- Companies, users, vehicles, drivers, bookings, booking approvals, allocations, trips, notifications and audit log screens.
- Backend-supported creation, edits, account and availability status changes, booking decisions and cancellation, allocation history cancellation, trip start/completion, notification read actions, and date-filtered operational reports.
- Company scope selector for platform administrator operations that require a company ID. Other users' requests use the authenticated user's company scope supplied by backend semantics.

The backend's authorization checks remain authoritative. The frontend does not issue write requests for resource types where the backend exposes no edit operation. API validation and business-rule messages are displayed from backend errors.

# VehicleRent backend

VehicleRent is a Spring Boot 4 / Java 21 REST API for company vehicle bookings, approvals, allocations, and trips. PostgreSQL is the source of truth for schema and data. Flyway owns schema changes; Hibernate validates mappings at startup.

## Run locally

Use the PostgreSQL connection already configured in `src/main/resources/application.properties`. Set a private JWT signing key of at least 32 bytes before starting the application:

```powershell
$env:JWT_SECRET = "replace-with-a-private-random-value-at-least-32-bytes-long"
$env:CORS_ALLOWED_ORIGIN = "http://localhost:3000"
.\mvnw.cmd spring-boot:run
```

Build and run tests with:

```powershell
.\mvnw.cmd package
```

Swagger UI is available at `http://localhost:8080/swagger-ui.html`; the OpenAPI document is at `http://localhost:8080/v3/api-docs`.

### Log in through Swagger (local profile)

1. Start PostgreSQL, then start the application with the local profile and a private JWT key:

   ```powershell
   $env:JWT_SECRET = "replace-with-a-private-random-value-at-least-32-bytes-long"
   $env:SPRING_PROFILES_ACTIVE = "local"
   .\mvnw.cmd spring-boot:run
   ```

2. Open `http://localhost:8080/swagger-ui.html`.
3. Expand `POST /api/auth/login`, choose **Try it out**, and submit:

   ```json
   {"email":"admin@vehiclerent.com","password":"Admin@12345"}
   ```

4. Copy the returned `accessToken`, select **Authorize**, and paste the token value. Swagger adds the `Bearer` prefix when it sends protected requests.

The local profile creates that SYSTEM_ADMIN only when no SYSTEM_ADMIN exists. The password is BCrypt-hashed before persistence. The initializer is not loaded by other profiles; SYSTEM_ADMIN cannot be assigned through the user API. Override the local bootstrap values with `LOCAL_SYSTEM_ADMIN_EMAIL` and `LOCAL_SYSTEM_ADMIN_PASSWORD` when needed.

## API groups

All APIs use `/api` and return a success/message/data/timestamp envelope, except `204 No Content` logout responses.

| Group | Endpoints |
| --- | --- |
| Authentication | `POST /auth/login`, `POST /auth/logout`, `GET /auth/me` |
| Companies | `GET/POST /companies`, `GET /companies/current`, `GET/PUT /companies/{id}`, `PATCH /companies/{id}/active` |
| Users | `GET/POST /users`, `GET/PUT /users/{id}`, `GET /users/me`, `PATCH /users/{id}/status` |
| Vehicles | `GET/POST /vehicles`, `PATCH /vehicles/{id}/status` |
| Drivers | `GET/POST /drivers`, `PATCH /drivers/{id}/status` |
| Bookings | `GET/POST /bookings`, `POST /bookings/{id}/cancel` |
| Approvals | `GET /booking-approvals`, `POST /booking-approvals/{bookingId}` |
| Allocations | `GET/POST /vehicle-allocations`, `POST /vehicle-allocations/{id}/cancel` |
| Trips | `GET /trips`, `GET /trips/{id}`, `POST /trips/{id}/start`, `POST /trips/{id}/complete` |
| Notifications | `GET /notifications`, `PATCH /notifications/{id}/read`, `POST /notifications/read-all` |
| Dashboard | `GET /dashboard` |
| Reports | `GET /reports/bookings`, `/reports/trips`, `/reports/vehicle-mileage`, `/reports/vehicle-utilization`, `/reports/driver-performance`, `/reports/booking-status-summary` |
| Audit | `GET /audit-logs` |

System administrators pass an explicit `companyId` query parameter for tenant-scoped operations. Other users' company is resolved from the authenticated account; a caller-supplied company ID must match it. Company-user operations reject inactive companies.

## Allocation and history rules

`V3__company_status_and_allocation_history.sql` adds `companies.is_active` and replaces the V2 one-allocation-per-booking constraint with a partial unique index that excludes cancelled allocations. Allocation decisions lock the tenant's company row in a transaction before checking overlapping vehicle and driver assignments. The allocation repository rejects delete operations; cancellation changes status and preserves the row as history.

JWT logout revokes the current token in the running application process until its expiry. The revocation list is in memory, so deployments with multiple instances or restart persistence should move it to a shared store before scaling out.


-- ==========================================
-- V2: CREATE REMAINING SYSTEM TABLES
-- Project: Multi-Company Vehicle Management
-- Database: vehicle_rent_db
-- ==========================================


-- 1. USERS
CREATE TABLE users (
    user_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    company_id BIGINT REFERENCES companies(company_id),
    role_id BIGINT NOT NULL REFERENCES roles(role_id),
    full_name VARCHAR(150) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    phone VARCHAR(20),
    password_hash VARCHAR(255) NOT NULL,
    account_status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT chk_user_status
        CHECK (account_status IN ('ACTIVE', 'INACTIVE', 'SUSPENDED')),

    CONSTRAINT uq_users_company_user
        UNIQUE (company_id, user_id)
);


-- 2. VEHICLES
CREATE TABLE vehicles (
    vehicle_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    company_id BIGINT NOT NULL REFERENCES companies(company_id),
    registration_number VARCHAR(30) NOT NULL,
    make VARCHAR(80) NOT NULL,
    model VARCHAR(80) NOT NULL,
    manufacture_year INTEGER,
    color VARCHAR(40),
    seating_capacity INTEGER NOT NULL,
    fuel_type VARCHAR(30),
    vehicle_status VARCHAR(30) NOT NULL DEFAULT 'AVAILABLE',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT uq_vehicle_registration
        UNIQUE (company_id, registration_number),

    CONSTRAINT uq_vehicle_company_id
        UNIQUE (company_id, vehicle_id),

    CONSTRAINT chk_vehicle_seats
        CHECK (seating_capacity > 0),

    CONSTRAINT chk_vehicle_year
        CHECK (manufacture_year IS NULL OR manufacture_year BETWEEN 1900 AND 2100),

    CONSTRAINT chk_vehicle_status
        CHECK (vehicle_status IN (
            'AVAILABLE', 'ALLOCATED', 'IN_USE',
            'MAINTENANCE', 'INACTIVE'
        ))
);


-- 3. DRIVERS
CREATE TABLE drivers (
    driver_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    company_id BIGINT NOT NULL REFERENCES companies(company_id),
    user_id BIGINT,
    full_name VARCHAR(150) NOT NULL,
    license_number VARCHAR(100) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    license_expiry_date DATE,
    driver_status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',

    CONSTRAINT uq_driver_license
        UNIQUE (company_id, license_number),

    CONSTRAINT uq_driver_company_id
        UNIQUE (company_id, driver_id),

    CONSTRAINT fk_driver_user
        FOREIGN KEY (company_id, user_id)
        REFERENCES users(company_id, user_id),

    CONSTRAINT chk_driver_status
        CHECK (driver_status IN ('ACTIVE', 'INACTIVE'))
);


-- 4. BOOKINGS
CREATE TABLE bookings (
    booking_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    company_id BIGINT NOT NULL REFERENCES companies(company_id),
    employee_id BIGINT NOT NULL,
    destination VARCHAR(200) NOT NULL,
    trip_purpose TEXT NOT NULL,
    departure_date TIMESTAMP NOT NULL,
    return_date TIMESTAMP NOT NULL,
    passenger_count INTEGER NOT NULL DEFAULT 1,
    booking_status VARCHAR(30) NOT NULL DEFAULT 'PENDING',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT uq_booking_company_id
        UNIQUE (company_id, booking_id),

    CONSTRAINT fk_booking_employee
        FOREIGN KEY (company_id, employee_id)
        REFERENCES users(company_id, user_id),

    CONSTRAINT chk_booking_dates
        CHECK (return_date > departure_date),

    CONSTRAINT chk_passenger_count
        CHECK (passenger_count > 0),

    CONSTRAINT chk_booking_status
        CHECK (booking_status IN (
            'PENDING', 'APPROVED', 'REJECTED',
            'ALLOCATED', 'IN_PROGRESS',
            'COMPLETED', 'CANCELLED'
        ))
);


-- 5. BOOKING APPROVALS
CREATE TABLE booking_approvals (
    approval_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    company_id BIGINT NOT NULL,
    booking_id BIGINT NOT NULL,
    manager_id BIGINT NOT NULL,
    decision VARCHAR(20) NOT NULL,
    comments TEXT,
    decision_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_approval_booking
        FOREIGN KEY (company_id, booking_id)
        REFERENCES bookings(company_id, booking_id),

    CONSTRAINT fk_approval_manager
        FOREIGN KEY (company_id, manager_id)
        REFERENCES users(company_id, user_id),

    CONSTRAINT chk_approval_decision
        CHECK (decision IN ('APPROVED', 'REJECTED'))
);


-- 6. VEHICLE ALLOCATIONS
CREATE TABLE vehicle_allocations (
    allocation_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    company_id BIGINT NOT NULL,
    booking_id BIGINT NOT NULL,
    vehicle_id BIGINT NOT NULL,
    driver_id BIGINT NOT NULL,
    allocated_by BIGINT NOT NULL,
    allocation_status VARCHAR(20) NOT NULL DEFAULT 'ASSIGNED',
    allocated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT uq_allocation_booking
        UNIQUE (company_id, booking_id),

    CONSTRAINT uq_allocation_company_id
        UNIQUE (company_id, allocation_id),

    CONSTRAINT fk_allocation_booking
        FOREIGN KEY (company_id, booking_id)
        REFERENCES bookings(company_id, booking_id),

    CONSTRAINT fk_allocation_vehicle
        FOREIGN KEY (company_id, vehicle_id)
        REFERENCES vehicles(company_id, vehicle_id),

    CONSTRAINT fk_allocation_driver
        FOREIGN KEY (company_id, driver_id)
        REFERENCES drivers(company_id, driver_id),

    CONSTRAINT fk_allocation_officer
        FOREIGN KEY (company_id, allocated_by)
        REFERENCES users(company_id, user_id),

    CONSTRAINT chk_allocation_status
        CHECK (allocation_status IN (
            'ASSIGNED', 'IN_PROGRESS',
            'COMPLETED', 'CANCELLED'
        ))
);


-- 7. TRIPS
CREATE TABLE trips (
    trip_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    company_id BIGINT NOT NULL,
    allocation_id BIGINT NOT NULL,
    actual_departure TIMESTAMP,
    actual_return TIMESTAMP,
    starting_mileage NUMERIC(12,2),
    ending_mileage NUMERIC(12,2),

    distance_covered NUMERIC(12,2)
        GENERATED ALWAYS AS (
            ending_mileage - starting_mileage
        ) STORED,

    trip_status VARCHAR(20) NOT NULL DEFAULT 'NOT_STARTED',

    CONSTRAINT uq_trip_allocation
        UNIQUE (company_id, allocation_id),

    CONSTRAINT fk_trip_allocation
        FOREIGN KEY (company_id, allocation_id)
        REFERENCES vehicle_allocations(company_id, allocation_id),

    CONSTRAINT chk_starting_mileage
        CHECK (starting_mileage IS NULL OR starting_mileage >= 0),

    CONSTRAINT chk_ending_mileage
        CHECK (ending_mileage IS NULL OR ending_mileage >= 0),

    CONSTRAINT chk_mileage_difference
        CHECK (
            ending_mileage IS NULL
            OR starting_mileage IS NULL
            OR ending_mileage >= starting_mileage
        ),

    CONSTRAINT chk_trip_dates
        CHECK (
            actual_return IS NULL
            OR actual_departure IS NULL
            OR actual_return >= actual_departure
        ),

    CONSTRAINT chk_trip_status
        CHECK (trip_status IN (
            'NOT_STARTED', 'IN_PROGRESS', 'COMPLETED'
        ))
);


-- 8. NOTIFICATIONS
CREATE TABLE notifications (
    notification_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    company_id BIGINT NOT NULL REFERENCES companies(company_id),
    user_id BIGINT NOT NULL,
    message TEXT NOT NULL,
    is_read BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_notification_user
        FOREIGN KEY (company_id, user_id)
        REFERENCES users(company_id, user_id)
);


-- 9. AUDIT LOGS
CREATE TABLE audit_logs (
    log_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    company_id BIGINT REFERENCES companies(company_id),
    user_id BIGINT REFERENCES users(user_id),
    action VARCHAR(100) NOT NULL,
    table_name VARCHAR(100),
    record_id BIGINT,
    details TEXT,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);


-- ==========================================
-- INDEXES
-- ==========================================

CREATE INDEX idx_users_company
ON users(company_id);

CREATE INDEX idx_users_role
ON users(role_id);

CREATE INDEX idx_vehicles_company
ON vehicles(company_id);

CREATE INDEX idx_drivers_company
ON drivers(company_id);

CREATE INDEX idx_bookings_company
ON bookings(company_id);

CREATE INDEX idx_bookings_employee
ON bookings(employee_id);

CREATE INDEX idx_bookings_status
ON bookings(booking_status);

CREATE INDEX idx_approvals_booking
ON booking_approvals(company_id, booking_id);

CREATE INDEX idx_allocations_vehicle
ON vehicle_allocations(company_id, vehicle_id);

CREATE INDEX idx_allocations_driver
ON vehicle_allocations(company_id, driver_id);

CREATE INDEX idx_trips_status
ON trips(trip_status);

CREATE INDEX idx_notifications_user
ON notifications(company_id, user_id);

CREATE INDEX idx_audit_company
ON audit_logs(company_id);

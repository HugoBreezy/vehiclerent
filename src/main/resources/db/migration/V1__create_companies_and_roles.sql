
-- V1: Create companies table
CREATE TABLE companies (
    company_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    company_name VARCHAR(150) NOT NULL,
    registration_number VARCHAR(100) UNIQUE,
    email VARCHAR(150) NOT NULL UNIQUE,
    phone VARCHAR(20),
    address TEXT,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- V1: Create roles table
CREATE TABLE roles (
    role_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    role_name VARCHAR(50) NOT NULL UNIQUE,
    description TEXT
);

-- Insert default system roles
INSERT INTO roles (role_name, description)
VALUES
('SYSTEM_ADMIN', 'Manages the entire platform'),
('COMPANY_ADMIN', 'Manages a registered company'),
('EMPLOYEE', 'Requests company vehicles'),
('MANAGER', 'Approves or rejects bookings'),
('FLEET_OFFICER', 'Manages vehicle allocation'),
('DRIVER', 'Manages assigned trips');

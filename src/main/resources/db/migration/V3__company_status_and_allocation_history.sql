ALTER TABLE companies
    ADD COLUMN is_active BOOLEAN NOT NULL DEFAULT TRUE;

ALTER TABLE vehicle_allocations
    DROP CONSTRAINT uq_allocation_booking;

CREATE UNIQUE INDEX uq_allocation_booking_active
    ON vehicle_allocations (company_id, booking_id)
    WHERE allocation_status <> 'CANCELLED';
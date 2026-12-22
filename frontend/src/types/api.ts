export type Role = 'SYSTEM_ADMIN' | 'COMPANY_ADMIN' | 'EMPLOYEE' | 'MANAGER' | 'FLEET_OFFICER' | 'DRIVER';
export interface ApiResponse<T> { success: boolean; message: string; data: T; timestamp: string }
export interface ApiError { success: boolean; message: string; errors?: string[]; timestamp?: string }
export interface User { id: number; companyId: number | null; fullName: string; email: string; phone: string | null; role: Role; status: string }
export interface Token { accessToken: string; tokenType: string; expiresIn: number; user: User }
export interface Company { id: number; name: string; registrationNumber: string | null; email: string; phone: string | null; address: string | null; active: boolean; createdAt: string | null }
export interface Vehicle { id: number; companyId: number; registrationNumber: string; make: string; model: string; manufactureYear: number | null; color: string | null; seatingCapacity: number; fuelType: string | null; status: string }
export interface Driver { id: number; companyId: number; userId: number | null; fullName: string; licenseNumber: string; phone: string; licenseExpiryDate: string | null; status: string }
export interface Booking { id: number; companyId: number; employeeId: number; destination: string; tripPurpose: string; departureDate: string; returnDate: string; passengerCount: number; status: string; createdAt: string | null }
export interface Approval { id: number; bookingId: number; managerId: number; decision: string; comments: string | null; decisionDate: string | null }
export interface Allocation { id: number; companyId: number; bookingId: number; vehicleId: number; driverId: number; allocatedBy: number; status: string; allocatedAt: string | null }
export interface Trip { id: number; allocationId: number; actualDeparture: string | null; actualReturn: string | null; startingMileage: number | null; endingMileage: number | null; distanceCovered: number | null; status: string }
export interface Notification { id: number; message: string; read: boolean; createdAt: string | null }
export interface Dashboard { totalVehicles: number; availableVehicles: number; allocatedVehicles: number; vehiclesInUse: number; vehiclesUnderMaintenance: number; totalBookings: number; pendingBookings: number; approvedBookings: number; rejectedBookings: number; ongoingTrips: number; completedTrips: number; totalDrivers: number; activeDrivers: number }
export interface AuditLog { id: number; companyId: number | null; userId: number | null; action: string; tableName: string | null; recordId: number | null; details: string | null; createdAt: string | null }
export type Row = Record<string, unknown> & { id?: number | string };

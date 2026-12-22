import type { Role } from '../types/api';
export const roleAccess: Record<string, Role[]> = {
  dashboard: ['SYSTEM_ADMIN','COMPANY_ADMIN','EMPLOYEE','MANAGER','FLEET_OFFICER','DRIVER'],
  companies: ['SYSTEM_ADMIN','COMPANY_ADMIN'], users: ['SYSTEM_ADMIN','COMPANY_ADMIN'], vehicles: ['SYSTEM_ADMIN','COMPANY_ADMIN','EMPLOYEE','MANAGER','FLEET_OFFICER','DRIVER'],
  drivers: ['SYSTEM_ADMIN','COMPANY_ADMIN','EMPLOYEE','MANAGER','FLEET_OFFICER','DRIVER'], bookings: ['SYSTEM_ADMIN','COMPANY_ADMIN','EMPLOYEE','MANAGER','FLEET_OFFICER'], approvals: ['SYSTEM_ADMIN','COMPANY_ADMIN','MANAGER'],
  allocations: ['SYSTEM_ADMIN','COMPANY_ADMIN','MANAGER','FLEET_OFFICER'], trips: ['SYSTEM_ADMIN','COMPANY_ADMIN','MANAGER','FLEET_OFFICER','DRIVER'], notifications: ['COMPANY_ADMIN','EMPLOYEE','MANAGER','FLEET_OFFICER','DRIVER'], reports: ['SYSTEM_ADMIN','COMPANY_ADMIN','MANAGER','FLEET_OFFICER'], audit: ['SYSTEM_ADMIN','COMPANY_ADMIN']
};
export const navItems = [
  { path: '/', label: 'Overview', icon: 'bi-grid-1x2-fill', key: 'dashboard' },
  { path: '/companies', label: 'Companies', icon: 'bi-buildings', key: 'companies' }, { path: '/users', label: 'People & access', icon: 'bi-people', key: 'users' },
  { path: '/vehicles', label: 'Vehicles', icon: 'bi-truck-front', key: 'vehicles' }, { path: '/drivers', label: 'Drivers', icon: 'bi-person-badge', key: 'drivers' },
  { path: '/bookings', label: 'Bookings', icon: 'bi-calendar2-check', key: 'bookings' }, { path: '/approvals', label: 'Approvals', icon: 'bi-check2-square', key: 'approvals' },
  { path: '/allocations', label: 'Allocations', icon: 'bi-diagram-3', key: 'allocations' }, { path: '/trips', label: 'Trips', icon: 'bi-signpost-split', key: 'trips' },
  { path: '/notifications', label: 'Notifications', icon: 'bi-bell', key: 'notifications' }, { path: '/reports', label: 'Reports', icon: 'bi-bar-chart-line', key: 'reports' }, { path: '/audit', label: 'Audit trail', icon: 'bi-shield-check', key: 'audit' }
];

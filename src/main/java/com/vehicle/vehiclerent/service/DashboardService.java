package com.vehicle.vehiclerent.service;
import com.vehicle.vehiclerent.dto.Views; import com.vehicle.vehiclerent.enums.*; import com.vehicle.vehiclerent.repository.*; import org.springframework.stereotype.Service;
@Service
public class DashboardService {
 private final VehicleRepository vehicles;private final DriverRepository drivers;private final BookingRepository bookings;private final TripRepository trips;private final CurrentUserService current;
 public DashboardService(VehicleRepository vehicles,DriverRepository drivers,BookingRepository bookings,TripRepository trips,CurrentUserService current){this.vehicles=vehicles;this.drivers=drivers;this.bookings=bookings;this.trips=trips;this.current=current;}
 public Views.Dashboard stats(Long requested){boolean global=current.hasRole("SYSTEM_ADMIN")&&requested==null;Long co=global?null:current.scopedCompanyId(requested);
  long tv=global?vehicles.count():vehicles.countByCompany_Id(co),av=global?vehicles.countByStatus(VehicleStatus.AVAILABLE):vehicles.countByCompany_IdAndStatus(co,VehicleStatus.AVAILABLE),al=global?vehicles.countByStatus(VehicleStatus.ALLOCATED):vehicles.countByCompany_IdAndStatus(co,VehicleStatus.ALLOCATED),iu=global?vehicles.countByStatus(VehicleStatus.IN_USE):vehicles.countByCompany_IdAndStatus(co,VehicleStatus.IN_USE),mt=global?vehicles.countByStatus(VehicleStatus.MAINTENANCE):vehicles.countByCompany_IdAndStatus(co,VehicleStatus.MAINTENANCE);
  long tb=global?bookings.count():bookings.countByCompany_Id(co),pe=global?bookings.countByStatus(BookingStatus.PENDING):bookings.countByCompany_IdAndStatus(co,BookingStatus.PENDING),ap=global?bookings.countByStatus(BookingStatus.APPROVED):bookings.countByCompany_IdAndStatus(co,BookingStatus.APPROVED),re=global?bookings.countByStatus(BookingStatus.REJECTED):bookings.countByCompany_IdAndStatus(co,BookingStatus.REJECTED);
  long on=global?trips.countByStatus(TripStatus.IN_PROGRESS):trips.countByCompanyIdAndStatus(co,TripStatus.IN_PROGRESS),done=global?trips.countByStatus(TripStatus.COMPLETED):trips.countByCompanyIdAndStatus(co,TripStatus.COMPLETED),td=global?drivers.count():drivers.countByCompany_Id(co),ad=global?drivers.countByStatus(DriverStatus.ACTIVE):drivers.countByCompany_IdAndStatus(co,DriverStatus.ACTIVE);
  return new Views.Dashboard(tv,av,al,iu,mt,tb,pe,ap,re,on,done,td,ad);
 }
}

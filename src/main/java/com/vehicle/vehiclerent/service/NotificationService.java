package com.vehicle.vehiclerent.service;
import com.vehicle.vehiclerent.dto.Views; import com.vehicle.vehiclerent.entity.*; import com.vehicle.vehiclerent.exception.ResourceNotFoundException; import com.vehicle.vehiclerent.repository.NotificationRepository; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.util.List;
@Service
public class NotificationService {
 private final NotificationRepository repo; private final CurrentUserService current;
 public NotificationService(NotificationRepository repo,CurrentUserService current){this.repo=repo;this.current=current;}
 public void notify(User user,String message){if(user==null||user.getCompany()==null)return;Notification n=new Notification();n.setCompanyId(user.getCompany().getId());n.setUser(user);n.setMessage(message);repo.save(n);}
 public List<Views.NotificationView> list(boolean unread){User u=current.user();if(u.getCompany()==null)throw new com.vehicle.vehiclerent.exception.ForbiddenException("Notifications require a company account");List<Notification> rows=unread?repo.findAllByCompanyIdAndUser_IdAndReadFalseOrderByCreatedAtDesc(u.getCompany().getId(),u.getId()):repo.findAllByCompanyIdAndUser_IdOrderByCreatedAtDesc(u.getCompany().getId(),u.getId());return rows.stream().map(this::view).toList();}
 @Transactional public Views.NotificationView markRead(Long id){User u=current.user();Notification n=repo.findByIdAndCompanyIdAndUser_Id(id,u.getCompany().getId(),u.getId()).orElseThrow(()->new ResourceNotFoundException("Notification not found"));n.setRead(true);return view(n);}
 @Transactional public int markAllRead(){User u=current.user();List<Notification> rows=repo.findAllByCompanyIdAndUser_IdAndReadFalseOrderByCreatedAtDesc(u.getCompany().getId(),u.getId());rows.forEach(n->n.setRead(true));return rows.size();}
 private Views.NotificationView view(Notification n){return new Views.NotificationView(n.getId(),n.getMessage(),n.isRead(),n.getCreatedAt());}
}

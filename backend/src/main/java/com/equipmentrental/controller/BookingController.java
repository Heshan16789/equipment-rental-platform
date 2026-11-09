package com.equipmentrental.controller;
import com.equipmentrental.entity.*; import com.equipmentrental.repository.*; import jakarta.validation.Valid; import jakarta.validation.constraints.NotNull;
import org.springframework.http.*; import org.springframework.security.core.annotation.AuthenticationPrincipal; import org.springframework.web.bind.annotation.*;
import java.time.*; import java.math.*; import java.util.*;
@RestController @RequestMapping("/api/bookings")
public class BookingController {
 private final BookingRepository bookings; private final EquipmentRepository equipment;
 public BookingController(BookingRepository b,EquipmentRepository e){bookings=b;equipment=e;}
 public record BookingRequest(@NotNull Long equipmentId,@NotNull LocalDate startDate,@NotNull LocalDate endDate){}
 @PostMapping public ResponseEntity<?> create(@AuthenticationPrincipal User user,@Valid @RequestBody BookingRequest r){
  if(r.startDate().isBefore(LocalDate.now())||r.endDate().isBefore(r.startDate()))return ResponseEntity.badRequest().body(Map.of("message","Choose valid rental dates"));
  Equipment item=equipment.findById(r.equipmentId()).orElse(null);if(item==null||!item.isAvailable())return ResponseEntity.badRequest().body(Map.of("message","Equipment is not available"));
  boolean conflict=bookings.existsByEquipmentIdAndStatusInAndStartDateLessThanEqualAndEndDateGreaterThanEqual(item.getId(),List.of(BookingStatus.PENDING,BookingStatus.CONFIRMED,BookingStatus.ACTIVE),r.endDate(),r.startDate());
  if(conflict)return ResponseEntity.status(409).body(Map.of("message","Equipment is already booked for those dates"));
  long days=java.time.temporal.ChronoUnit.DAYS.between(r.startDate(),r.endDate())+1;Booking b=new Booking();b.setCustomer(user);b.setEquipment(item);b.setStartDate(r.startDate());b.setEndDate(r.endDate());b.setTotalPrice(item.getPricePerDay().multiply(BigDecimal.valueOf(days)));return ResponseEntity.status(201).body(bookings.save(b));
 }
 @GetMapping("/mine") public List<Booking> mine(@AuthenticationPrincipal User user){return bookings.findByCustomerIdOrderByCreatedAtDesc(user.getId());}
 @PatchMapping("/{id}/cancel") public ResponseEntity<?> cancel(@PathVariable Long id,@AuthenticationPrincipal User user){Booking b=bookings.findById(id).orElse(null);if(b==null)return ResponseEntity.notFound().build();if(!b.getCustomer().getId().equals(user.getId()))return ResponseEntity.status(403).body(Map.of("message","Not your booking"));if(b.getStatus()==BookingStatus.COMPLETED||b.getStatus()==BookingStatus.CANCELLED)return ResponseEntity.badRequest().body(Map.of("message","This booking cannot be cancelled"));b.setStatus(BookingStatus.CANCELLED);return ResponseEntity.ok(bookings.save(b));}
}

package com.equipmentrental.controller;
import com.equipmentrental.entity.*;import com.equipmentrental.repository.*;import org.springframework.http.ResponseEntity;import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/api/admin")
public class AdminController {
 private final BookingRepository bookings;private final EquipmentRepository equipment;private final UserRepository users;
 public AdminController(BookingRepository b,EquipmentRepository e,UserRepository u){bookings=b;equipment=e;users=u;}
 @GetMapping("/overview") public Map<String,Object> overview(){var all=bookings.findAll();return Map.of("equipmentCount",equipment.count(),"customerCount",users.count(),"bookingCount",all.size(),"pendingCount",all.stream().filter(b->b.getStatus()==BookingStatus.PENDING).count(),"bookings",bookings.findAllByOrderByCreatedAtDesc());}
 @PatchMapping("/bookings/{id}/status") public ResponseEntity<?> status(@PathVariable Long id,@RequestBody Map<String,String> body){try{BookingStatus status=BookingStatus.valueOf(body.getOrDefault("status",""));Booking b=bookings.findById(id).orElse(null);if(b==null)return ResponseEntity.notFound().build();b.setStatus(status);return ResponseEntity.ok(bookings.save(b));}catch(Exception e){return ResponseEntity.badRequest().body(Map.of("message","Invalid booking status"));}}
}

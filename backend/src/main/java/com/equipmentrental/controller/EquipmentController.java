package com.equipmentrental.controller;
import com.equipmentrental.entity.Equipment; import com.equipmentrental.repository.EquipmentRepository;
import jakarta.validation.Valid; import jakarta.validation.constraints.*; import org.springframework.http.*; import org.springframework.security.core.annotation.AuthenticationPrincipal; import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal; import java.util.*;
@RestController @RequestMapping("/api/equipment")
public class EquipmentController {
 private final EquipmentRepository repo; public EquipmentController(EquipmentRepository r){repo=r;}
 public record EquipmentRequest(@NotBlank String name,@NotBlank String category,String description,@NotNull @DecimalMin("0.01") BigDecimal pricePerDay,String imageUrl,String location,Boolean available){}
 @GetMapping public List<Equipment> all(@RequestParam(required=false) String search,@RequestParam(required=false) String category){return repo.findAll().stream().filter(e->search==null||e.getName().toLowerCase().contains(search.toLowerCase())||e.getDescription()!=null&&e.getDescription().toLowerCase().contains(search.toLowerCase())).filter(e->category==null||category.isBlank()||e.getCategory().equalsIgnoreCase(category)).toList();}
 @GetMapping("/{id}") public ResponseEntity<?> one(@PathVariable Long id){return repo.findById(id).<ResponseEntity<?>>map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());}
 @PostMapping public ResponseEntity<Equipment> create(@Valid @RequestBody EquipmentRequest r){Equipment e=new Equipment();apply(e,r);return ResponseEntity.status(201).body(repo.save(e));}
 @PutMapping("/{id}") public ResponseEntity<?> update(@PathVariable Long id,@Valid @RequestBody EquipmentRequest r){Equipment e=repo.findById(id).orElse(null);if(e==null)return ResponseEntity.notFound().build();apply(e,r);return ResponseEntity.ok(repo.save(e));}
 @DeleteMapping("/{id}") public ResponseEntity<?> delete(@PathVariable Long id){if(!repo.existsById(id))return ResponseEntity.notFound().build();repo.deleteById(id);return ResponseEntity.noContent().build();}
 private void apply(Equipment e,EquipmentRequest r){e.setName(r.name());e.setCategory(r.category());e.setDescription(r.description());e.setPricePerDay(r.pricePerDay());e.setImageUrl(r.imageUrl());e.setLocation(r.location());if(r.available()!=null)e.setAvailable(r.available());}
}

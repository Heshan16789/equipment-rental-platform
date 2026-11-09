package com.equipmentrental.repository;
import com.equipmentrental.entity.Equipment; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface EquipmentRepository extends JpaRepository<Equipment,Long> { List<Equipment> findByAvailableTrue(); List<Equipment> findByCategoryIgnoreCase(String category); }

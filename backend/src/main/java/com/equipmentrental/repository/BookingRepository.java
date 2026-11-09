package com.equipmentrental.repository;
import com.equipmentrental.entity.*; import org.springframework.data.jpa.repository.JpaRepository; import java.time.LocalDate; import java.util.List;
public interface BookingRepository extends JpaRepository<Booking,Long> {
 List<Booking> findByCustomerIdOrderByCreatedAtDesc(Long id);
 List<Booking> findAllByOrderByCreatedAtDesc();
 boolean existsByEquipmentIdAndStatusInAndStartDateLessThanEqualAndEndDateGreaterThanEqual(Long equipmentId, List<BookingStatus> statuses, LocalDate end, LocalDate start);
}

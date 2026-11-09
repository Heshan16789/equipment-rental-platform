package com.equipmentrental.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity @Table(name="bookings")
public class Booking {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private User customer;
 @ManyToOne(optional=false) private Equipment equipment;
 @Column(nullable=false) private LocalDate startDate;
 @Column(nullable=false) private LocalDate endDate;
 @Column(nullable=false, precision=10, scale=2) private BigDecimal totalPrice;
 @Enumerated(EnumType.STRING) @Column(nullable=false) private BookingStatus status=BookingStatus.PENDING;
 private LocalDateTime createdAt=LocalDateTime.now();
 public Long getId(){return id;} public User getCustomer(){return customer;} public void setCustomer(User v){customer=v;}
 public Equipment getEquipment(){return equipment;} public void setEquipment(Equipment v){equipment=v;}
 public LocalDate getStartDate(){return startDate;} public void setStartDate(LocalDate v){startDate=v;}
 public LocalDate getEndDate(){return endDate;} public void setEndDate(LocalDate v){endDate=v;}
 public BigDecimal getTotalPrice(){return totalPrice;} public void setTotalPrice(BigDecimal v){totalPrice=v;}
 public BookingStatus getStatus(){return status;} public void setStatus(BookingStatus v){status=v;}
 public LocalDateTime getCreatedAt(){return createdAt;}
}

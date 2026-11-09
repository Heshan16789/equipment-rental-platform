package com.equipmentrental.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity @Table(name="equipment")
public class Equipment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String name;
 @Column(nullable=false) private String category;
 @Column(length=2000) private String description;
 @Column(nullable=false, precision=10, scale=2) private BigDecimal pricePerDay;
 private String imageUrl;
 private String location;
 private boolean available=true;
 private LocalDateTime createdAt=LocalDateTime.now();
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
 public String getCategory(){return category;} public void setCategory(String v){category=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public BigDecimal getPricePerDay(){return pricePerDay;} public void setPricePerDay(BigDecimal v){pricePerDay=v;}
 public String getImageUrl(){return imageUrl;} public void setImageUrl(String v){imageUrl=v;}
 public String getLocation(){return location;} public void setLocation(String v){location=v;}
 public boolean isAvailable(){return available;} public void setAvailable(boolean v){available=v;}
 public LocalDateTime getCreatedAt(){return createdAt;}
}

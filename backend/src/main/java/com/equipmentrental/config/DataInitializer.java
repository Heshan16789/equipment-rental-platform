package com.equipmentrental.config;
import com.equipmentrental.entity.*;import com.equipmentrental.repository.*;import org.springframework.beans.factory.annotation.Value;import org.springframework.boot.CommandLineRunner;import org.springframework.context.annotation.Bean;import org.springframework.context.annotation.Configuration;import org.springframework.security.crypto.password.PasswordEncoder;import java.math.BigDecimal;
@Configuration
public class DataInitializer {
 @Value("${ADMIN_EMAIL:}") private String adminEmail;@Value("${ADMIN_PASSWORD:}") private String adminPassword;
 @Bean CommandLineRunner seed(EquipmentRepository equipment,UserRepository users,PasswordEncoder encoder){return args->{
  if(adminEmail!=null&&!adminEmail.isBlank()&&adminPassword!=null&&!adminPassword.isBlank()&&!users.existsByEmail(adminEmail.toLowerCase())){User admin=new User();admin.setName("Platform Admin");admin.setEmail(adminEmail.toLowerCase());admin.setPassword(encoder.encode(adminPassword));admin.setRole(Role.ADMIN);users.save(admin);}
  if(equipment.count()==0){add(equipment,"Mini Excavator","Construction","Compact excavator for small construction and landscaping jobs.",120,"https://images.unsplash.com/photo-1504307651254-35680f356dfd?auto=format&fit=crop&w=900&q=80","Colombo");add(equipment,"Power Generator","Generators","Portable generator for reliable temporary power.",45,"https://images.unsplash.com/photo-1581092160607-ee22621dd758?auto=format&fit=crop&w=900&q=80","Gampaha");add(equipment,"Professional Drill","Power Tools","Heavy-duty drill for workshop and site use.",25,"https://images.unsplash.com/photo-1504148455328-c376907d081c?auto=format&fit=crop&w=900&q=80","Colombo");add(equipment,"Lawn Mower","Landscaping","Reliable mower for garden and grounds maintenance.",30,"https://images.unsplash.com/photo-1599685315640-6ec1e9f3c6f1?auto=format&fit=crop&w=900&q=80","Matara");}
 };}
 private void add(EquipmentRepository r,String n,String c,String d,int price,String image,String loc){Equipment e=new Equipment();e.setName(n);e.setCategory(c);e.setDescription(d);e.setPricePerDay(BigDecimal.valueOf(price));e.setImageUrl(image);e.setLocation(loc);r.save(e);}
}

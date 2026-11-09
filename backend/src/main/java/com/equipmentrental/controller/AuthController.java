package com.equipmentrental.controller;
import com.equipmentrental.dto.AuthDtos.*; import com.equipmentrental.entity.*; import com.equipmentrental.repository.UserRepository; import com.equipmentrental.security.JwtService;
import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final UserRepository users; private final PasswordEncoder encoder; private final JwtService jwt;
 public AuthController(UserRepository u,PasswordEncoder e,JwtService j){users=u;encoder=e;jwt=j;}
 @PostMapping("/register") public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest r){if(users.existsByEmail(r.email().toLowerCase()))return ResponseEntity.badRequest().body(java.util.Map.of("message","An account with this email already exists"));User u=new User();u.setName(r.name().trim());u.setEmail(r.email().toLowerCase().trim());u.setPassword(encoder.encode(r.password()));u.setRole(Role.CUSTOMER);users.save(u);return ResponseEntity.status(201).body(response(u));}
 @PostMapping("/login") public ResponseEntity<?> login(@Valid @RequestBody LoginRequest r){var user=users.findByEmail(r.email().toLowerCase()).orElse(null);if(user==null||!encoder.matches(r.password(),user.getPassword()))return ResponseEntity.status(401).body(java.util.Map.of("message","Invalid email or password"));return ResponseEntity.ok(response(user));}
 private AuthResponse response(User u){return new AuthResponse(jwt.generate(u),new UserResponse(u.getId(),u.getName(),u.getEmail(),u.getRole().name()));}
}

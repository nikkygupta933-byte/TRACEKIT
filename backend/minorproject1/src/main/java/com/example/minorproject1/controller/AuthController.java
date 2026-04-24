package com.example.minorproject1.controller;

import java.time.LocalDateTime;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.example.minorproject1.entity.User;
import com.example.minorproject1.repository.UserRepository;
import com.example.minorproject1.service.EmailService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private EmailService emailService;

    // 🔐 Password validation
    public boolean isValidPassword(String password) {
        return password.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=]).{8,}$");
    }

    // ✅ SIGNUP
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody User user) {

        // 1️⃣ Check duplicate email
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("User already exists");
        }

        // 2️⃣ Validate password
        if (!isValidPassword(user.getPassword())) {
            return ResponseEntity.badRequest().body("Password must contain uppercase, lowercase, number, special char & 8+ length");
        }

        // 3️⃣ Encode password
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // 4️⃣ Set role
        user.setRole("USER");

        // 5️⃣ Save user
        userRepository.save(user);

        return ResponseEntity.ok("User registered successfully");
    }

    // ✅ LOGIN
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {

        User dbUser = userRepository.findByEmail(user.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(user.getPassword(), dbUser.getPassword())) {
            return ResponseEntity.badRequest().body("Invalid password");
        }

        return ResponseEntity.ok("Login successful");
    }

    // ✅ SEND OTP (FORGOT PASSWORD)
    @PostMapping("/send-otp")
    public ResponseEntity<?> sendOtp(@RequestBody User user) {

        User dbUser = userRepository.findByEmail(user.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Generate 6 digit OTP
        String otp = String.format("%06d", new Random().nextInt(999999));

        dbUser.setOtp(otp);
        dbUser.setOtpExpiry(LocalDateTime.now().plusMinutes(5));

        userRepository.save(dbUser);

        // Send email
        emailService.sendOtp(dbUser.getEmail(), otp);

        return ResponseEntity.ok("OTP sent to your email");
    }

    // ✅ RESET PASSWORD
    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(@RequestBody User user) {

        User dbUser = userRepository.findByEmail(user.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Validate OTP
        if (dbUser.getOtp() == null ||
            !dbUser.getOtp().equals(user.getOtp()) ||
            dbUser.getOtpExpiry().isBefore(LocalDateTime.now())) {

            return ResponseEntity.badRequest().body("Invalid or expired OTP");
        }

        // Validate new password
        if (!isValidPassword(user.getPassword())) {
            return ResponseEntity.badRequest().body("Weak password");
        }

        // Update password
        dbUser.setPassword(passwordEncoder.encode(user.getPassword()));
        dbUser.setOtp(null);
        dbUser.setOtpExpiry(null);

        userRepository.save(dbUser);

        return ResponseEntity.ok("Password reset successful");
    }
}
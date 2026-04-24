package com.example.minorproject1.service;

import java.time.LocalDateTime;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.example.minorproject1.config.JwtUtil;
import com.example.minorproject1.entity.User;
import com.example.minorproject1.repository.UserRepository;
//import com.example.minorproject1.service.EmailService;
@Service
public class AuthService {

    @Autowired
    private UserRepository repo;

    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private EmailService emailService;

    @Autowired
    private JwtUtil jwtUtil;

    // SIGNUP
    public String signup(User user) {
        user.setPassword(encoder.encode(user.getPassword()));
        user.setRole("USER");
        repo.save(user);
        return "Registered";
    }

    // LOGIN
    public String login(String email, String password) {
        User user = repo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!encoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Wrong password");
        }

        return jwtUtil.generateToken(email);
    }

    // SEND OTP
    public String sendOtp(String email) {
        User user = repo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String otp = String.valueOf(new Random().nextInt(999999));

        user.setOtp(otp);
        user.setOtpExpiry(LocalDateTime.now().plusMinutes(5));

        repo.save(user);
        emailService.sendOtp(email, otp);

        return "OTP sent";
    }

    // RESET PASSWORD
    public String resetPassword(String email, String otp, String newPassword) {
        User user = repo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!otp.equals(user.getOtp()) ||
            user.getOtpExpiry().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Invalid OTP");
        }

        user.setPassword(encoder.encode(newPassword));
        repo.save(user);

        return "Password reset successful";
    }
}
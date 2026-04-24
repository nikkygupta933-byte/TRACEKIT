package com.example.minorproject1.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.minorproject1.dto.UserDto;
import com.example.minorproject1.entity.User;
import com.example.minorproject1.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    // SAVE USER
    public User save(UserDto dto) {

        User data = new User();

        // Auto timestamp
        data.setCreatedAt(LocalDateTime.now());

        // Mapping DTO → Entity
        data.setName(dto.getName());
        data.setEmail(dto.getEmail());
        data.setPassword(dto.getPassword()); // ✅ FIXED
        data.setRole(dto.getRole());         // ✅ FIXED

        return repo.save(data);
    }

    // GET ALL USERS
    public List<User> getAll() {
        return repo.findAll();
    }

    // GET USER BY ID
    public User getById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    // DELETE USER
    public String delete(Integer id) {
        repo.deleteById(id);
        return "User Deleted Successfully";
    }
}
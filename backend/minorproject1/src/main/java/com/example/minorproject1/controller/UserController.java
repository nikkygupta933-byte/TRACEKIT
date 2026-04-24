package com.example.minorproject1.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.minorproject1.dto.UserDto;
import com.example.minorproject1.entity.User;
import com.example.minorproject1.service.UserService;

import jakarta.validation.Valid;

import java.util.List;


@CrossOrigin
@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService service;

   
   // POST (Save)
    @PostMapping
public ResponseEntity<?> save(@Valid@RequestBody UserDto dto) {
    return ResponseEntity.ok(service.save(dto));
}
    // GET ALL
    @GetMapping
    public List<User> getAll() {
        return service.getAll();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public User getById(@PathVariable Integer id) {
        return service.getById(id);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id) {
        return service.delete(id);
    }
}
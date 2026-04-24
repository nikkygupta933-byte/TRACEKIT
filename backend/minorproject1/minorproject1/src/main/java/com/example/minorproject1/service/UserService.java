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

    // Save
    public User save(UserDto dto) {
           
              User data=new User();
data.setCreatedAt(LocalDateTime.now());
       

         data.setName(dto.getName());
         data.setEmail(dto.getEmail()); 
    
    return repo.save(data);
}
    // Get All
    public List<User> getAll() {
        return repo.findAll();
    }

    // Get by Id
    public User getById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    // Delete
    public String delete(Integer id) {
        repo.deleteById(id);
        return "Deleted";
    }
}
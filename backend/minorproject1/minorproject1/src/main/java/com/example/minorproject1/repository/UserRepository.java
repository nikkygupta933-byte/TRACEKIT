package com.example.minorproject1.repository;






import org.springframework.data.jpa.repository.JpaRepository;


import com.example.minorproject1.entity.User;

public interface UserRepository extends JpaRepository<User,Integer>{
}
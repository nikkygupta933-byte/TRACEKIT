package com.example.minorproject1.repository;


import org.springframework.data.jpa.repository.JpaRepository;


import com.example.minorproject1.entity.Student;



public interface StudentRepository extends JpaRepository<Student, Integer> {
}
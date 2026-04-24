package com.example.minorproject1.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.minorproject1.entity.Cases;



public interface CasesRepository extends JpaRepository<Cases, Integer> {
}
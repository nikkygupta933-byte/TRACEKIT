package com.example.minorproject1.repository;


import org.springframework.data.jpa.repository.JpaRepository;


import com.example.minorproject1.entity.Reports;



public interface ReportsRepository extends JpaRepository<Reports, Integer> {
}
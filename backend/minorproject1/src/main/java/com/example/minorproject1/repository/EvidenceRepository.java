package com.example.minorproject1.repository;


import org.springframework.data.jpa.repository.JpaRepository;


import com.example.minorproject1.entity.Evidence;



public interface EvidenceRepository extends JpaRepository<Evidence, Integer> {
}
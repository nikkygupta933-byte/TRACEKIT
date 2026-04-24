package com.example.minorproject1.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.minorproject1.entity.Aianalysis;

public interface AianalysisRepository extends JpaRepository<Aianalysis, Integer> {
    List<Aianalysis> findByCaseId(String caseId);
}
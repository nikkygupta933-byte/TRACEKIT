package com.example.minorproject1.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "ai_analysis")
@Data
public class Aianalysis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer analysisId;

    @Column(nullable = false)
    private String caseId;

    @Column(nullable = false)
    private String result;

    @Column(nullable = false)
    private Float confidenceSore;

    @Column(nullable = false)
    private LocalDateTime analyzedAt;
}
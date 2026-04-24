package com.example.minorproject1.entity;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity

@Getter
@Setter
@Table(name="ai_analysis")
public class Aianalysis {

    @Column(name="analysis_id")
    @Id
    @GeneratedValue(strategy =GenerationType.IDENTITY)
    private Integer analysisId;
    
    @Column(name="case_id")
    private Integer caseId;

    @Column(name="result")
    private String result;


    @Column(name ="confidence_score")
    private float confidenceSore;

    @Column (name="analyzed_at")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime analyzedAt;


    
}

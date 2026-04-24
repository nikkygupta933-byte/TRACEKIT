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
@Table(name ="reports")
@Getter
@Setter
public class Reports {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    @Column(name="report_id")
    private Integer reportId;

    @Column(name="case_id")
    private Integer caseId;

    @Column(name="report_text")
    private String reportText;

    @Column(name="generated_at")
     @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime  generatedAt;

    
}

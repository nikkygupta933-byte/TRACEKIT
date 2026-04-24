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
@Table(name ="evidence")
public class Evidence {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    @Column(name="evidence_id")
    private Integer evidenceId;

    @Column(name="case_id")
    private Integer caseId;

    @Column(name="file_name")
    private String fileName;

    @Column(name="file_path")
    private String filePath;

    @Column(name="uploaded_by")
    private Integer  uploadedBy;

    @Column(name="uploaded_at")
     @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime  uploadedAt;

    
}

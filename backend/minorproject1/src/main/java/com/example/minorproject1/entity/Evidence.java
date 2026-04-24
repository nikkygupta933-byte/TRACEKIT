package com.example.minorproject1.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "evidence")
public class Evidence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer evidenceId;
@Column(name = "status")
private String status;
    private String caseId;
    private String fileName;
    private String filePath;
    private Integer uploadedBy;
    private LocalDateTime uploadedAt;
}
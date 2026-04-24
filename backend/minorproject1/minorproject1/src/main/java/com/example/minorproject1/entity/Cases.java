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

@Entity@Setter@Getter
@Table(name ="cases")
public class Cases {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    @Column(name="case_id")
    private Integer caseId;

    @Column(name="case_title")
    private String caseTitle;

    @Column(name="case_type")
    private String CaseType;

    @Column(name="status")
    private String status;

    @Column(name="created_by")
    private Integer creratedBy;

     @Column(name="created_at")
      @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime creratedAt;


    
}

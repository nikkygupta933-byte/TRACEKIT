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
@Table(name ="Case_notes")
public class Casenotes {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    @Column(name="note_id")
    private Integer noteId;

    @Column(name="case_id")
    private Integer caseId;

    @Column(name="note")
    private String note;

    @Column(name="added_by")
    private Integer addedBy;

    @Column(name="added_at")
     @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime  addedAt;


    
}

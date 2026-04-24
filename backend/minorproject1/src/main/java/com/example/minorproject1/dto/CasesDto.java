package com.example.minorproject1.dto;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

@Data
public class CasesDto {
    private Integer id;
    private String title;
    private String caseType;
    private String status;
    private String priority;
    private String location;
    private String description;
    private String complainant;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime createdAt;
}
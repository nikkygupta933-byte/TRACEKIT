package com.example.minorproject1.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AianalysisDto {

    private int analysisId;

    @NotNull(message = "caseId is required")
    private String caseId;

    @NotBlank(message = "result cannot be empty")
    private String result;

    @DecimalMin(value = "0.0", message = "confidenceScore must be at least 0.0")
    @DecimalMax(value = "1.0", message = "confidenceScore must be at most 1.0")
    private float confidenceSore;

    @NotNull(message = "analyzedAt is required")
    private LocalDateTime analyzedAt;
}
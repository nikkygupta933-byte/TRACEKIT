package com.example.minorproject1.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CaseInputDto {

    @NotNull(message = "caseId is required")
    private String caseId;

    @NotBlank(message = "description cannot be empty")
    private String description;
}
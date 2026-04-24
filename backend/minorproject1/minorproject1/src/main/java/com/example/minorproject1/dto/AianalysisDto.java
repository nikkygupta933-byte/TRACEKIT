package com.example.minorproject1.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class AianalysisDto {
    

    private int analysisId;

  
  @NotNull(message = "caseId is required")

    private Integer caseId;


    @NotBlank(message = "Result cannot be empty")
     private String result;

   @DecimalMin(value = "0.0" ,message = "confidence must be>=0")
   @DecimalMax(value = "1.0",message = "confidence must be <=1")
      private float confidenceSore;

   @NotNull(message = "analyzed date is required")
       private LocalDateTime analyzedAt;

}
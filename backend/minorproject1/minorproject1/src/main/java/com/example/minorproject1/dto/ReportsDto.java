package com.example.minorproject1.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
public class ReportsDto {
      private Integer reportId;

      @NotNull(message = "caseId is required")
       private Integer caseId;

       @NotBlank(message = "Report text cannot be empty")
       @Size(min=10,max=500,message="Report must be between 10 to 500 characters")
       private String reportText;
       
       private LocalDateTime  generatedAt;

}

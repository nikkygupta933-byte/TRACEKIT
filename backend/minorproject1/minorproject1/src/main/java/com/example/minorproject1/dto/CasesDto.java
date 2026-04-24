package com.example.minorproject1.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class CasesDto {
    
       
     private Integer caseId;

     @NotBlank(message = "CourseTitle must be add")
      private String caseTitle;

      @NotBlank(message = "which type of case")
     private String CaseType;

     @NotBlank(message = "please will that status")
      private String status;

      @NotNull(message = "createdby is required")
       private Integer creratedBy;
        private LocalDateTime creratedAt;
}

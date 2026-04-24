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
public class EvidenceDto {
    
    private int evidenceId;

    @NotNull(message = "caseId is required")
       private    Integer caseId;
@NotBlank(message = "file name cannot be empty")
          private String fileName;
          @NotBlank(message = "filepath cannot be empty")
           private String filePath;
           @NotNull(message = "uploadedBy id required")
            private Integer  uploadedBy;
            private LocalDateTime  uploadedAt;
}

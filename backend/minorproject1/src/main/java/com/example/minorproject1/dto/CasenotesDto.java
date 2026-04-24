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
public class CasenotesDto {
    

     private Integer noteId;

     @NotNull(message = "caseId cannot be null")
     private Integer caseId;

     @NotBlank(message = "note cannot be empty")
     @Size(min =3,max = 500,message ="note must written in between 3 to 500 charcters.")
      private String note;

@NotNull(message = "Addedby must be reuired")

 private int addedBy;

 private LocalDateTime  addedAt;
}

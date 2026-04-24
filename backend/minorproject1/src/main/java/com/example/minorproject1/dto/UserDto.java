package com.example.minorproject1.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Data
@Setter
public class UserDto {
    
    private Integer id;
    @NotBlank(message = "plz enter the name")
    private String name;
    @NotBlank(message = "plz enter the email")
    private String email;
    @NotBlank(message = "role is required")
    private String role;
    private LocalDateTime createdAt;
    public String getPassword() {
        
        throw new UnsupportedOperationException("Unimplemented method 'getPassword'");
    }
}

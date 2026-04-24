package com.example.minorproject1.dto;

import java.util.List;
import lombok.Data;

@Data
public class FlaskResponseDto {
    private List<String> keywords;
    private String category;
    private String priority;
    private Double confidence;
}
package com.example.minorproject1.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.minorproject1.dto.AianalysisDto;
import com.example.minorproject1.dto.CasesDto;
import com.example.minorproject1.dto.FlaskResponseDto;
import com.example.minorproject1.entity.Aianalysis;
import com.example.minorproject1.repository.AianalysisRepository;

@Service
public class AianalysisService {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private AianalysisRepository aianalysisRepository;

    public AianalysisDto analyzeCase(CasesDto input) {

        String flaskUrl = "http://localhost:5000/analyze";

        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("text", input.getDescription());

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, String>> requestEntity =
                new HttpEntity<>(requestBody, headers);

        ResponseEntity<FlaskResponseDto> response =
                restTemplate.postForEntity(
                        flaskUrl,
                        requestEntity,
                        FlaskResponseDto.class
                );

        FlaskResponseDto flaskResponse = response.getBody();

        String generatedCaseId = generateCaseId(input.getId());

        Aianalysis entity = new Aianalysis();
        entity.setCaseId(generatedCaseId);

        if (flaskResponse != null) {
            entity.setResult(flaskResponse.getCategory() + " - " + flaskResponse.getPriority());
            entity.setConfidenceSore(flaskResponse.getConfidence().floatValue());
        } else {
            entity.setResult("Analysis Failed");
            entity.setConfidenceSore(0.0f);
        }

        entity.setAnalyzedAt(LocalDateTime.now());

        // SAVE INTO MYSQL
        Aianalysis savedEntity = aianalysisRepository.save(entity);

        // RETURN DTO
        AianalysisDto dto = new AianalysisDto();
        dto.setAnalysisId(savedEntity.getAnalysisId());
        dto.setCaseId(savedEntity.getCaseId());
        dto.setResult(savedEntity.getResult());
        dto.setConfidenceSore(savedEntity.getConfidenceSore());
        dto.setAnalyzedAt(savedEntity.getAnalyzedAt());

        return dto;
    }

    private String generateCaseId(Integer id) {
        int year = LocalDate.now().getYear();
        return "CK-" + year + "-" + String.format("%04d", id);
    }
}
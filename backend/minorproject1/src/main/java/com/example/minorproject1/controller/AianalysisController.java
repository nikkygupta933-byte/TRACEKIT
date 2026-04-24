package com.example.minorproject1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.minorproject1.dto.AianalysisDto;
import com.example.minorproject1.dto.CasesDto;
import com.example.minorproject1.service.AianalysisService;

@RestController
@RequestMapping("/api/Aianalysis")
@CrossOrigin(origins = "*")
public class AianalysisController {

    @Autowired
    private AianalysisService aianalysisService;

    @GetMapping("/test")
    public String test() {
        return "Aianalysis controller working";
    }

    @PostMapping("/analyze")
    public ResponseEntity<AianalysisDto> analyze(@RequestBody CasesDto casesDto) {
        System.out.println("POST /api/Aianalysis/analyze hit");
        AianalysisDto result = aianalysisService.analyzeCase(casesDto);
        return ResponseEntity.ok(result);
    }
}
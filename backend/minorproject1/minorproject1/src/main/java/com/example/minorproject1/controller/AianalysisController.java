package com.example.minorproject1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.minorproject1.entity.Aianalysis;
import com.example.minorproject1.service.AianalysisService;

import jakarta.validation.Valid;

import com.example.minorproject1.dto.AianalysisDto;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@CrossOrigin
@RestController
@RequestMapping("/api/Aianalysis")
public class AianalysisController {

    @Autowired
    private AianalysisService service;
private static final Logger logger = LoggerFactory.getLogger(AianalysisController.class);

@PostMapping
public ResponseEntity <?>save(@Valid@RequestBody AianalysisDto dto) {
if(dto == null){
    logger.error("Received null DTO in POST request");
    throw new RuntimeException("Invalid data");
}
     logger.info("POST /api/Aianalysis called");
    return ResponseEntity.ok(service.save(dto));
}
    
    @GetMapping
public ResponseEntity<?> getAll(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size,
        @RequestParam(defaultValue = "id") String sortBy,
        @RequestParam(defaultValue = "asc") String direction) {

            logger.info("GET /api/Aianalysis called with page={}, size={}, sortBy={}, direction={}",
            page, size, sortBy, direction);
    return ResponseEntity.ok(
            service.getAll(page, size, sortBy, direction)
    );
}

    // GET BY ID
    @GetMapping("/{id}")
    public Aianalysis getById(@PathVariable Integer id) {
        return service.getById(id);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id) {
        return service.delete(id);
    }
}
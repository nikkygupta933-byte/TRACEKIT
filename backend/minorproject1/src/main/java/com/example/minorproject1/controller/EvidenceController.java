package com.example.minorproject1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.minorproject1.dto.EvidenceDto;
import com.example.minorproject1.entity.Evidence;
import com.example.minorproject1.service.EvidenceService;

import jakarta.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@CrossOrigin
@RestController
@RequestMapping("/api/evidence")
public class EvidenceController {

    @Autowired
    private EvidenceService service;

    private static final Logger logger = LoggerFactory.getLogger(EvidenceController.class);

    @PostMapping
    public ResponseEntity<?> save(@Valid @RequestBody EvidenceDto dto) {

        if (dto == null) {
            logger.error("Received null DTO in POST request");
            throw new RuntimeException("Invalid data");
        }

        logger.info("POST /api/evidence called");
        return ResponseEntity.ok(service.save(dto));
    }

    @GetMapping
    public ResponseEntity<?> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "evidenceId") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        return ResponseEntity.ok(service.getAll(page, size, sortBy, direction));
    }

    @GetMapping("/{id}")
    public Evidence getById(@PathVariable Integer id) {
        return service.getById(id);
    }
    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Integer id, @RequestParam String status) {
        return ResponseEntity.ok(service.updateStatus(id, status));
}

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id) {
        return service.delete(id);
    }
}
package com.example.minorproject1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.minorproject1.entity.Casenotes;
import com.example.minorproject1.service.CasenotesService;


import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.example.minorproject1.dto.CasenotesDto;


@CrossOrigin
@RestController
@RequestMapping("/api/Casenotes")
public class CasenotesController {

    @Autowired
    private CasenotesService service;
private static final Logger logger = LoggerFactory.getLogger(CasenotesController.class);
    // POST (Save)
    @PostMapping
public ResponseEntity <?>save(@Valid@RequestBody CasenotesDto dto) {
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

    
            
     logger.info("GET /api/Casenotes called with page={}, size={}, sortBy={}, direction={}",page, size, sortBy, direction);
    return ResponseEntity.ok(
            service.getAll(page, size, sortBy, direction)
    );
}


    // GET BY ID
    @GetMapping("/{id}")
    public Casenotes getById(@PathVariable Integer id) {
        return service.getById(id);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id) {
        return service.delete(id);
    }
}
package com.example.minorproject1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import com.example.minorproject1.entity.Cases;
import com.example.minorproject1.service.CasesService;

import jakarta.validation.Valid;
import com.example.minorproject1.dto.CasesDto;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@CrossOrigin
@RestController
@RequestMapping("/api/Cases")
public class CasesController {

    @Autowired
    private CasesService service;
private static final Logger logger = LoggerFactory.getLogger(CasenotesController.class);
    // POST (Save)
   @PostMapping
public ResponseEntity<?> save(@Valid@RequestBody CasesDto dto) {
    if(dto == null){
    logger.error("Received null DTO in POST request");
    throw new RuntimeException("Invalid data");
}
     logger.info("POST /api/Cases called");
    return ResponseEntity.ok(service.save(dto));
}
    @GetMapping
public ResponseEntity<?> getAll(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size,
        @RequestParam(defaultValue = "id") String sortBy,
        @RequestParam(defaultValue = "asc") String direction) {

    return ResponseEntity.ok(
            service.getAll(page, size, sortBy, direction));
}



    // GET BY ID
    @GetMapping("/{id}")
    public Cases getById(@PathVariable Integer id) {
        return service.getById(id);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id) {
        return service.delete(id);
    }
}
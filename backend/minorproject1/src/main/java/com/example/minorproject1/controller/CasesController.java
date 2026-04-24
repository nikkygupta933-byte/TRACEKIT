package com.example.minorproject1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.minorproject1.entity.Cases;
import com.example.minorproject1.service.CasesService;
import com.example.minorproject1.dto.CasesDto;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/cases")
@CrossOrigin("*")
public class CasesController {

    @Autowired
    private CasesService service;

    @PostMapping
    public ResponseEntity<?> save(@Valid @RequestBody CasesDto dto) {
        return ResponseEntity.ok(service.save(dto));
    }

    @GetMapping
    public ResponseEntity<?> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        return ResponseEntity.ok(service.getAll(page, size, sortBy, direction));
    }

    @GetMapping("/{id}")
    public Cases getById(@PathVariable Integer id) {
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id) {
        return service.delete(id);
    }
}
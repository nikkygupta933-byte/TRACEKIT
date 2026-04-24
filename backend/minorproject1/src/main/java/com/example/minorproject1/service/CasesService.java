package com.example.minorproject1.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import com.example.minorproject1.dto.CasesDto;
import com.example.minorproject1.entity.Cases;
import com.example.minorproject1.repository.CasesRepository;

import java.time.LocalDateTime;

@Service
public class CasesService {

    @Autowired
    private CasesRepository repo;

    // ✅ SAVE CASE
    public Cases save(CasesDto dto) {

        Cases data = new Cases();

        data.setTitle(dto.getTitle());
        data.setCaseType(dto.getCaseType());
        data.setPriority(dto.getPriority());
        data.setLocation(dto.getLocation());
        data.setDescription(dto.getDescription());
        data.setComplainant(dto.getComplainant());

        // ✅ FIXED STATUS
        if (dto.getStatus() == null || dto.getStatus().isEmpty()) {
            data.setStatus("Open");
        } else {
            data.setStatus(dto.getStatus());
        }

        data.setCreatedAt(LocalDateTime.now());

        // 🔥 SUMMARY GENERATE
        data.setSummary(generateSummary(data));

        return repo.save(data);
    }

    // 🔥 SUMMARY METHOD
    public String generateSummary(Cases c) {
        return "This case involves " + c.getTitle() +
               ". It is categorized as " + c.getCaseType() +
               " with " + c.getPriority() +
               " priority and currently " + c.getStatus() +
               ". Investigation is ongoing.";
    }

    // GET ALL
    public Page<Cases> getAll(int page, int size, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase("desc") ?
                Sort.by(sortBy).descending() :
                Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);
        return repo.findAll(pageable);
    }

    // GET BY ID
    public Cases getById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    // DELETE
    public String delete(Integer id) {
        repo.deleteById(id);
        return "Deleted";
    }
}
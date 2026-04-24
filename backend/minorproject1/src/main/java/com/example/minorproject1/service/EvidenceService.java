package com.example.minorproject1.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.minorproject1.dto.EvidenceDto;
import com.example.minorproject1.entity.Evidence;
import com.example.minorproject1.repository.EvidenceRepository;

@Service
public class EvidenceService {

    @Autowired
    private EvidenceRepository repo;

    public Evidence save(EvidenceDto dto) {
        Evidence data = new Evidence();

        data.setUploadedAt(LocalDateTime.now());
        data.setCaseId(dto.getCaseId());
        data.setFileName(dto.getFileName());
        data.setFilePath(dto.getFilePath());
        data.setUploadedBy(dto.getUploadedBy());
        data.setStatus("Pending");

        return repo.save(data);
    }

    public Page<Evidence> getAll(int page, int size, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);
        return repo.findAll(pageable);
    }

    public Evidence getById(Integer id) {
        return repo.findById(id).orElse(null);
    }
    public Evidence updateStatus(Integer id, String status) {
    Evidence evidence = repo.findById(id).orElseThrow(() -> new RuntimeException("Evidence not found"));
    evidence.setStatus(status);
    return repo.save(evidence);
}

    public String delete(Integer id) {
        repo.deleteById(id);
        return "Deleted";
    }
}
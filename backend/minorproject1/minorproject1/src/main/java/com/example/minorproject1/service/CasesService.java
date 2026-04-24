package com.example.minorproject1.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.example.minorproject1.dto.CasesDto;

import com.example.minorproject1.entity.Cases;
import com.example.minorproject1.repository.CasesRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.data.domain.Sort;

import java.time.LocalDateTime;


@Service
public class CasesService {

    @Autowired
    private CasesRepository repo;

    // Save
    public Cases save(CasesDto dto) {
        Cases data=new Cases();

        data.setCreratedAt(LocalDateTime.now());

        data.setCaseTitle(dto.getCaseTitle());
         data.setCaseType(dto.getCaseType()); 
          data.setStatus(dto.getStatus());
           data.setCreratedBy(dto.getCreratedBy());
    return repo.save(data);
}

    //get
public Page<Cases> getAll(int page, int size, String sortBy, String direction) {

    Sort sort = direction.equalsIgnoreCase("desc") ?
            Sort.by(sortBy).descending() :
            Sort.by(sortBy).ascending();

    Pageable pageable = PageRequest.of(page, size, sort);

    return repo.findAll(pageable);
}

    // Get by Id
    public Cases getById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    // Delete
    public String delete(Integer id) {
        repo.deleteById(id);
        return "Deleted";
    }
}
package com.example.minorproject1.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;


import com.example.minorproject1.entity.Reports;
import com.example.minorproject1.dto.ReportsDto;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.data.domain.Sort;
import com.example.minorproject1.repository.ReportsRepository;

import java.time.LocalDateTime;


@Service
public class ReportsService {

    @Autowired
    private ReportsRepository repo;

    // Save
   public Reports save(ReportsDto dto) {
    
            Reports data=new Reports();

       data.setGeneratedAt(LocalDateTime.now());

         data.setCaseId(dto.getCaseId());
         data.setReportText(dto.getReportText()); 
    return repo.save(data);
}

    //get
public Page<Reports> getAll(int page, int size, String sortBy, String direction) {

    Sort sort = direction.equalsIgnoreCase("desc") ?
            Sort.by(sortBy).descending() :
            Sort.by(sortBy).ascending();

    Pageable pageable = PageRequest.of(page, size, sort);

    return repo.findAll(pageable);
}


    // Get by Id
    public Reports getById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    // Delete
    public String delete(Integer id) {
        repo.deleteById(id);
        return "Deleted";
    }
}
package com.example.minorproject1.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import com.example.minorproject1.dto.CasenotesDto;

import com.example.minorproject1.entity.Casenotes;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.data.domain.Sort;



import com.example.minorproject1.repository.CasenotesRepository;



@Service
public class CasenotesService{

    @Autowired
    private CasenotesRepository repo;

    // Save
    public Casenotes save(CasenotesDto dto) {
        Casenotes data=new Casenotes();
        data.setCaseId(dto.getCaseId());
    data.setNote(dto.getNote());
    data.setAddedBy(dto.getAddedBy());
    return repo.save(data);
}

      
//get
public Page<Casenotes> getAll(int page, int size, String sortBy, String direction) {

    Sort sort = direction.equalsIgnoreCase("desc") ?
            Sort.by(sortBy).descending() :
            Sort.by(sortBy).ascending();

    Pageable pageable = PageRequest.of(page, size, sort);

    return repo.findAll(pageable);
}

    // Get by Id
    public Casenotes getById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    // Delete
    public String delete(Integer id) {
        repo.deleteById(id);
        return "Deleted";
    }
}
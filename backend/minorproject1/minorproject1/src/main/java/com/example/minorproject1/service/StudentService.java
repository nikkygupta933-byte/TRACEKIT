package com.example.minorproject1.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;


import com.example.minorproject1.entity.Student;
import com.example.minorproject1.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.data.domain.Sort;



@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    // Save
    public Student save(Student data) {
    return repo.save(data);
}

    //get
public Page<Student> getAll(int page, int size, String sortBy, String direction) {

    Sort sort = direction.equalsIgnoreCase("desc") ?
            Sort.by(sortBy).descending() :
            Sort.by(sortBy).ascending();

    Pageable pageable = PageRequest.of(page, size, sort);

    return repo.findAll(pageable);
}
    // Get by Id
    public Student getById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    // Delete
    public String delete(Integer id) {
        repo.deleteById(id);
        return "Deleted";
    }
}
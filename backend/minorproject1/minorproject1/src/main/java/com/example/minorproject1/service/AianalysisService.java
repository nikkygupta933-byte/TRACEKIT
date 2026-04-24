package com.example.minorproject1.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.minorproject1.dto.AianalysisDto;
import com.example.minorproject1.entity.Aianalysis;
import com.example.minorproject1.repository.AianalysisRepository;



import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

@Service
public class AianalysisService {

    @Autowired
    private AianalysisRepository repo;

    // Save
   public Aianalysis save(AianalysisDto dto) {
    Aianalysis data=new Aianalysis();
    data.setCaseId(dto.getCaseId());
    data.setResult(dto.getResult());
    data.setConfidenceSore(dto.getConfidenceSore());

    return repo.save(data);
}

   
//get
public Page<Aianalysis> getAll(int page, int size, String sortBy, String direction) {

    Sort sort = direction.equalsIgnoreCase("desc") ?
            Sort.by(sortBy).descending() :
            Sort.by(sortBy).ascending();

    Pageable pageable = PageRequest.of(page, size, sort);

    return repo.findAll(pageable);
}

    // Get by Id
    public Aianalysis getById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    // Delete
    public String delete(Integer id) {
        repo.deleteById(id);
        return "Deleted";
    }
}

package com.example.minorproject1.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.minorproject1.entity.Casenotes;

public interface CasenotesRepository extends JpaRepository<Casenotes, Integer> {
}
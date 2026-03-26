package com.example.lawservice.service;

import com.example.lawservice.entity.Law;
import com.example.lawservice.repository.LawRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LawService {

    private final LawRepository repository;

    public LawService(LawRepository repository) {
        this.repository = repository;
    }

    public List<Law> getAll() {
        return repository.findAll();
    }

    public Law save(Law law) {
        return repository.save(law);
    }
}

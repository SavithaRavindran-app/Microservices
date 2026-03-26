package com.example.lawservice.controller;

import com.example.lawservice.entity.Law;
import com.example.lawservice.service.LawService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/laws")
@CrossOrigin
public class LawController {

    private final LawService service;

    public LawController(LawService service) {
        this.service = service;
    }

    @GetMapping
    public List<Law> getAll() {
        return service.getAll();
    }

    @PostMapping
    public Law create(@RequestBody Law law) {
        return service.save(law);
    }
}

package com.example.searchservice.controller;

import com.example.searchservice.model.Law;
import com.example.searchservice.service.SearchService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/search")
@CrossOrigin
public class SearchController {

    private final SearchService service;

    public SearchController(SearchService service) {
        this.service = service;
    }

    @GetMapping
    public List<Law> search(@RequestParam String keyword) {
        return service.search(keyword);
    }
}

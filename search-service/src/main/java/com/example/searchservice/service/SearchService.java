package com.example.searchservice.service;

import com.example.searchservice.model.Law;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SearchService {

    private final RestTemplate restTemplate = new RestTemplate();

    public List<Law> search(String keyword) {

        // Call law-service
        Law[] laws = restTemplate.getForObject(
                "http://localhost:8081/laws",
                Law[].class
        );

        List<Law> lawList = Arrays.asList(laws);

        // Filter results
        return lawList.stream()
                .filter(law ->
                        law.getCrime().toLowerCase().contains(keyword.toLowerCase()) ||
                                law.getDescription().toLowerCase().contains(keyword.toLowerCase())
                )
                .collect(Collectors.toList());
    }
}

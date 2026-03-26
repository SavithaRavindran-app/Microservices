package com.example.searchservice.service;

import com.example.searchservice.model.Law;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SearchService {

   private final LawClient lawClient;

    public SearchService(LawClient lawClient) {
        this.lawClient = lawClient;
    }

    public List<Law> search(String keyword) {

        // Fetch from law-service using Feign
        List<Law> lawList = lawClient.getAllLaws();

        // Filter results
        return lawList.stream()
                .filter(law ->
                        law.getCrime().toLowerCase().contains(keyword.toLowerCase()) ||
                                law.getDescription().toLowerCase().contains(keyword.toLowerCase())
                )
                .collect(Collectors.toList());
    }
}

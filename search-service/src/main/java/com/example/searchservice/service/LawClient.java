package com.example.searchservice.service;

import com.example.searchservice.model.Law;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "law-service")
public interface LawClient {

    @GetMapping("/laws")
    List<Law> getAllLaws();
}



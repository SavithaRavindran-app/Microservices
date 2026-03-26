package com.example.searchservice.model;

import lombok.Data;

@Data
public class Law {

    private Long id;
    private String crime;
    private String section;
    private String description;
}

package com.example.elasticsearch.dto;

public record SearchRequest(
    String q,
    String category,
    Double minPrice,
    Double maxPrice,
    int page,
    int size
) {
    public SearchRequest {
        if (page < 0) page = 0;
        if (size <= 0) size = 10;
    }
}

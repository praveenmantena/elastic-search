package com.example.elasticsearch.controller;

import com.example.elasticsearch.model.Product;
import com.example.elasticsearch.service.SearchService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/search")
@RequiredArgsConstructor
@Tag(name = "Search", description = "Elasticsearch full-text search and autocomplete")
public class SearchController {

    private final SearchService searchService;

    @GetMapping
    @Operation(summary = "Full-text search with optional filters")
    public ResponseEntity<List<Product>> search(
        @RequestParam(required = false) String q,
        @RequestParam(required = false) String category,
        @RequestParam(required = false) Double minPrice,
        @RequestParam(required = false) Double maxPrice,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(searchService.search(q, category, minPrice, maxPrice, page, size));
    }

    @GetMapping("/autocomplete")
    @Operation(summary = "Autocomplete suggestions by product name prefix")
    public ResponseEntity<List<Product>> autocomplete(@RequestParam String prefix) {
        return ResponseEntity.ok(searchService.autocomplete(prefix));
    }

    @GetMapping("/category/{category}")
    @Operation(summary = "Find products by category")
    public ResponseEntity<List<Product>> findByCategory(@PathVariable String category) {
        return ResponseEntity.ok(searchService.findByCategory(category));
    }
}

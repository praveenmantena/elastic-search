package com.example.elasticsearch.service;

import co.elastic.clients.elasticsearch._types.query_dsl.*;
import com.example.elasticsearch.model.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.elasticsearch.client.elc.NativeQuery;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SearchService {

    private final ElasticsearchOperations elasticsearchOperations;

    public List<Product> search(String query, String category, Double minPrice, Double maxPrice,
                                 int page, int size) {
        BoolQuery.Builder boolQuery = new BoolQuery.Builder();

        // Full-text multi_match on name and description
        if (query != null && !query.isBlank()) {
            boolQuery.must(Query.of(q -> q
                .multiMatch(mm -> mm
                    .fields("name", "description")
                    .query(query)
                    .type(TextQueryType.BestFields)
                )
            ));
        }

        // Category filter
        if (category != null && !category.isBlank()) {
            boolQuery.filter(Query.of(q -> q
                .term(t -> t
                    .field("category")
                    .value(category)
                )
            ));
        }

        // Price range filter
        if (minPrice != null || maxPrice != null) {
            RangeQuery.Builder rangeBuilder = new RangeQuery.Builder().field("price");
            if (minPrice != null) rangeBuilder.gte(co.elastic.clients.json.JsonData.of(minPrice));
            if (maxPrice != null) rangeBuilder.lte(co.elastic.clients.json.JsonData.of(maxPrice));
            boolQuery.filter(Query.of(q -> q.range(rangeBuilder.build())));
        }

        NativeQuery nativeQuery = NativeQuery.builder()
            .withQuery(Query.of(q -> q.bool(boolQuery.build())))
            .withPageable(PageRequest.of(page, size))
            .build();

        SearchHits<Product> hits = elasticsearchOperations.search(nativeQuery, Product.class);
        return hits.getSearchHits().stream()
            .map(SearchHit::getContent)
            .collect(Collectors.toList());
    }

    public List<Product> autocomplete(String prefix) {
        NativeQuery nativeQuery = NativeQuery.builder()
            .withQuery(Query.of(q -> q
                .prefix(p -> p
                    .field("name")
                    .value(prefix.toLowerCase())
                )
            ))
            .withPageable(PageRequest.of(0, 10))
            .build();

        SearchHits<Product> hits = elasticsearchOperations.search(nativeQuery, Product.class);
        return hits.getSearchHits().stream()
            .map(SearchHit::getContent)
            .collect(Collectors.toList());
    }

    public List<Product> findByCategory(String category) {
        NativeQuery nativeQuery = NativeQuery.builder()
            .withQuery(Query.of(q -> q
                .term(t -> t
                    .field("category")
                    .value(category)
                )
            ))
            .build();

        SearchHits<Product> hits = elasticsearchOperations.search(nativeQuery, Product.class);
        return hits.getSearchHits().stream()
            .map(SearchHit::getContent)
            .collect(Collectors.toList());
    }
}

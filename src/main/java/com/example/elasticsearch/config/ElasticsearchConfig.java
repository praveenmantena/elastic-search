package com.example.elasticsearch.config;

import com.example.elasticsearch.model.Product;
import com.example.elasticsearch.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;
import java.util.List;

@Configuration
public class ElasticsearchConfig {

    @Bean
    CommandLineRunner seedData(ProductRepository productRepository) {
        return args -> {
            // Only seed if the index is empty
            if (productRepository.count() > 0) {
                return;
            }

            List<Product> products = List.of(
                Product.builder()
                    .name("Apple MacBook Pro 16")
                    .description("Powerful laptop with M3 Pro chip, 18GB RAM, and 512GB SSD. Perfect for developers and creatives.")
                    .category("Electronics")
                    .price(2499.99)
                    .tags(List.of("laptop", "apple", "m3", "professional"))
                    .inStock(true)
                    .rating(4.8)
                    .createdAt(LocalDateTime.now().minusDays(10))
                    .build(),

                Product.builder()
                    .name("Sony WH-1000XM5 Headphones")
                    .description("Industry-leading noise canceling wireless headphones with 30-hour battery life.")
                    .category("Electronics")
                    .price(349.99)
                    .tags(List.of("headphones", "sony", "wireless", "noise-canceling"))
                    .inStock(true)
                    .rating(4.7)
                    .createdAt(LocalDateTime.now().minusDays(8))
                    .build(),

                Product.builder()
                    .name("Samsung 4K OLED TV 55\"")
                    .description("Stunning 55-inch 4K OLED display with HDR support and smart TV features.")
                    .category("Electronics")
                    .price(1299.99)
                    .tags(List.of("tv", "samsung", "oled", "4k", "smart-tv"))
                    .inStock(false)
                    .rating(4.6)
                    .createdAt(LocalDateTime.now().minusDays(15))
                    .build(),

                Product.builder()
                    .name("Clean Code by Robert C. Martin")
                    .description("A handbook of agile software craftsmanship. Essential reading for every software developer.")
                    .category("Books")
                    .price(35.99)
                    .tags(List.of("programming", "software", "clean-code", "agile"))
                    .inStock(true)
                    .rating(4.9)
                    .createdAt(LocalDateTime.now().minusDays(30))
                    .build(),

                Product.builder()
                    .name("The Pragmatic Programmer")
                    .description("From Journeyman to Master. Classic guide to programming practices and software development principles.")
                    .category("Books")
                    .price(29.99)
                    .tags(List.of("programming", "software", "pragmatic", "career"))
                    .inStock(true)
                    .rating(4.8)
                    .createdAt(LocalDateTime.now().minusDays(25))
                    .build(),

                Product.builder()
                    .name("Designing Data-Intensive Applications")
                    .description("The big ideas behind reliable, scalable, and maintainable systems. Essential for backend engineers.")
                    .category("Books")
                    .price(49.99)
                    .tags(List.of("databases", "distributed-systems", "backend", "architecture"))
                    .inStock(true)
                    .rating(4.9)
                    .createdAt(LocalDateTime.now().minusDays(20))
                    .build(),

                Product.builder()
                    .name("Nike Air Max 270")
                    .description("Lifestyle shoe featuring the Max Air unit for all-day comfort and bold style.")
                    .category("Clothing")
                    .price(149.99)
                    .tags(List.of("shoes", "nike", "running", "lifestyle"))
                    .inStock(true)
                    .rating(4.5)
                    .createdAt(LocalDateTime.now().minusDays(5))
                    .build(),

                Product.builder()
                    .name("Levi's 501 Original Jeans")
                    .description("The original straight fit jeans. Classic 5-pocket styling with iconic Levi's look.")
                    .category("Clothing")
                    .price(79.99)
                    .tags(List.of("jeans", "levis", "denim", "classic"))
                    .inStock(true)
                    .rating(4.4)
                    .createdAt(LocalDateTime.now().minusDays(7))
                    .build(),

                Product.builder()
                    .name("Patagonia Down Jacket")
                    .description("Lightweight and warm down jacket made with recycled materials. Great for outdoor adventures.")
                    .category("Clothing")
                    .price(229.99)
                    .tags(List.of("jacket", "patagonia", "outdoor", "sustainable"))
                    .inStock(false)
                    .rating(4.7)
                    .createdAt(LocalDateTime.now().minusDays(12))
                    .build(),

                Product.builder()
                    .name("Yoga Mat Premium Non-Slip")
                    .description("Extra thick 6mm yoga mat with non-slip surface, carrying strap, and alignment lines.")
                    .category("Sports")
                    .price(59.99)
                    .tags(List.of("yoga", "fitness", "mat", "exercise"))
                    .inStock(true)
                    .rating(4.6)
                    .createdAt(LocalDateTime.now().minusDays(3))
                    .build(),

                Product.builder()
                    .name("Adjustable Dumbbell Set 5-52.5 lbs")
                    .description("Space-saving adjustable dumbbells that replace 15 sets of weights. Quick dial adjustment system.")
                    .category("Sports")
                    .price(399.99)
                    .tags(List.of("dumbbells", "weights", "fitness", "home-gym"))
                    .inStock(true)
                    .rating(4.8)
                    .createdAt(LocalDateTime.now().minusDays(6))
                    .build(),

                Product.builder()
                    .name("Garmin Forerunner 265 GPS Watch")
                    .description("Running smartwatch with AMOLED display, training load insights, and up to 15 days battery.")
                    .category("Sports")
                    .price(449.99)
                    .tags(List.of("watch", "garmin", "running", "gps", "smartwatch"))
                    .inStock(true)
                    .rating(4.7)
                    .createdAt(LocalDateTime.now().minusDays(9))
                    .build()
            );

            productRepository.saveAll(products);
            System.out.println("Seeded " + products.size() + " products into Elasticsearch.");
        };
    }
}

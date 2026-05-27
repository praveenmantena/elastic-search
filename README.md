# Elastic Search — Spring Boot + Elasticsearch Demo

A Spring Boot application demonstrating full-text product search powered by Elasticsearch 8.x.

## What is Elasticsearch?

Elasticsearch is a distributed, RESTful search and analytics engine built on Apache Lucene. It stores data as JSON documents and enables:

- **Full-text search**: Analyze and tokenize text so "wireless headphones" matches "noise-canceling wireless headphones"
- **Relevance scoring**: Results are ranked by how well they match the query using BM25 algorithm
- **Faceted filtering**: Filter by keyword fields (category, tags) while full-text searching
- **Autocomplete**: Prefix queries return suggestions as users type
- **Aggregations**: Count, average, min/max across large datasets in milliseconds

## Tech Stack

- Java 17, Spring Boot 3.2.3
- Spring Data Elasticsearch
- Elasticsearch 8.12.0
- Kibana 8.12.0 (dashboard)
- Lombok, SpringDoc OpenAPI

## Quick Start

### 1. Start Elasticsearch + Kibana

```bash
docker-compose up -d
```

Wait ~30 seconds for Elasticsearch to be ready, then verify:

```bash
curl http://localhost:9200
```

### 2. Run the Application

```bash
./mvnw spring-boot:run
```

On startup, 12 sample products are automatically seeded across 4 categories: Electronics, Books, Clothing, Sports.

### 3. Open Swagger UI

```
http://localhost:8080/swagger-ui.html
```

### 4. Open Kibana

```
http://localhost:5601
```

## API Endpoints

### Products (CRUD)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/products` | Create a product |
| GET | `/api/products` | Get all products |
| GET | `/api/products/{id}` | Get product by ID |
| PUT | `/api/products/{id}` | Update a product |
| DELETE | `/api/products/{id}` | Delete a product |

### Search

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/search?q=laptop` | Full-text search |
| GET | `/api/search/autocomplete?prefix=so` | Autocomplete suggestions |
| GET | `/api/search/category/Electronics` | Products by category |

## curl Examples

**Full-text search:**
```bash
curl "http://localhost:8080/api/search?q=wireless+noise+canceling"
```

**Search with category filter:**
```bash
curl "http://localhost:8080/api/search?q=programming&category=Books"
```

**Search with price range:**
```bash
curl "http://localhost:8080/api/search?minPrice=100&maxPrice=500&category=Electronics"
```

**Autocomplete (type "gar" to find Garmin):**
```bash
curl "http://localhost:8080/api/search/autocomplete?prefix=gar"
```

**All products in Sports category:**
```bash
curl "http://localhost:8080/api/search/category/Sports"
```

**Paginated search:**
```bash
curl "http://localhost:8080/api/search?q=jacket&page=0&size=5"
```

**Create a product:**
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Mechanical Keyboard",
    "description": "Tactile mechanical switches with RGB backlighting",
    "category": "Electronics",
    "price": 129.99,
    "tags": ["keyboard", "mechanical", "rgb"],
    "inStock": true,
    "rating": 4.5
  }'
```

## How Full-Text Search Works

When you index a product name like "Sony WH-1000XM5 Headphones":

1. **Analysis**: The standard analyzer lowercases and tokenizes it into `[sony, wh, 1000xm5, headphones]`
2. **Inverted index**: Each token maps to the document IDs that contain it
3. **Query time**: A search for "noise canceling headphones" finds all documents containing those tokens
4. **Scoring**: BM25 ranks results by term frequency and inverse document frequency

The `multi_match` query used in `SearchService.search()` searches across both `name` and `description` fields simultaneously, returning the most relevant results first.

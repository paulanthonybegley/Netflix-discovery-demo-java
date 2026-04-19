# Netflix Discovery - Educational Guide

This document explains the Semantic and Syntax decisions made in implementing the Netflix Discovery use case using Spring Modulith and SQLite.

## Table of Contents
1. [Architecture Overview](#architecture-overview)
2. [Project Structure](#project-structure)
3. [Database Design](#database-design)
4. [Entity Layer](#entity-layer)
5. [Repository Layer](#repository-layer)
6. [Service Layer](#service-layer)
7. [API Layer](#api-layer)
8. [GraphQL Schema](#graphql-schema)
9. [Key Design Decisions](#key-design-decisions)

---

## Architecture Overview

### Why Spring Modulith?

In Netflix's production system, they use 3000+ microservices. For learning, we use **Spring Modulith** which provides:
- **Modular monolith** architecture
- Clear boundaries between modules
- Single deployment unit (simpler than microservices)
- Can be extracted to microservices later if needed

```
┌─────────────────────────────────────────────┐
│         Spring Modulith App                 │
│  ┌─────────────────────────────────────┐   │
│  │    content-discovery module          │   │
│  │    - SearchService                   │   │
│  └─────────────────────────────────────┘   │
│  ┌─────────────────────────────────────┐   │
│  │    recommendations module             │   │
│  │    - RecommendationService          │   │
│  └─────────────────────────────────────┘   │
│  ┌─────────────────────────────────────┐   │
│  │    user-preferences module           │   │
│  │    - UserPreferenceService          │   │
│  └─────────────────────────────────────┘   │
│  ┌─────────────────────────────────────┐   │
│  │    media module                      │   │
│  │    - MediaService                   │   │
│  └─────────────────────────────────────┘   │
│  ┌─────────────────────────────────────┐   │
│  │         SQLite Database               │   │
│  └─────────────────────────────────────┘   │
└─────────────────────────────────────────────┘
```

### Why SQLite?

- **Single file database** - No server installation needed
- **Zero configuration** - Works out of the box
- **Educational purpose** - Understand database concepts without operational complexity
- Can be swapped for PostgreSQL/MySQL in production

---

## Project Structure

### Directory Organization

```
src/
├── main/
│   ├── java/
│   │   └── com/netflix/discovery/
│   │       ├── NetflixDiscoveryApplication.java  # Main class
│   │       ├── api/                             # API layer
│   │       │   ├── resolver/                    # GraphQL resolvers
│   │       │   ├── DiscoveryRestController.java   # REST endpoints
│   │       │   └── IndexController.java
│   │       └── domain/                          # Business layer
│   │           ├── entity/                     # Domain models
│   │           ├── repository/               # Data access
│   │           └── service/                  # Business logic
│   └── resources/
│       ├── application.yml                    # Configuration
│       ├── schema.sql                       # DB schema
│       ├── data.sql                       # Sample data
│       └── graphql/
│           └── schema.graphqls             # GraphQL schema
└── test/
    └── java/
        └── com/netflix/discovery/
            └── TitleEntityTest.java
```

### Package Naming Convention

```
com.netflix.discovery
├── api           - Controllers, resolvers
├── domain       - Business logic
│   ├── entity   - Domain objects
│   ├── repository - Data access
│   └── service  - Business services
```

**Why this structure?**
- Follows standard Java package conventions
- Separates concerns (API vs Business vs Data)
- Industry-standard layering

---

## Database Design

### Schema (SQLite)

```sql
-- Titles (movies and shows)
CREATE TABLE titles (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    type TEXT NOT NULL,                    -- 'movie' or 'show'
    title TEXT NOT NULL,
    synopsis TEXT,
    release_year INTEGER,
    rating REAL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Categories/Genres
CREATE TABLE categories (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL UNIQUE
);

-- Many-to-Many relationship
CREATE TABLE title_categories (
    title_id INTEGER NOT NULL,
    category_id INTEGER NOT NULL,
    PRIMARY KEY (title_id, category_id),
    FOREIGN KEY (title_id) REFERENCES titles(id),
    FOREIGN KEY (category_id) REFERENCES categories(id)
);

-- Artwork (posters, thumbnails)
CREATE TABLE artwork (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    title_id INTEGER NOT NULL,
    url TEXT NOT NULL,
    width INTEGER,
    height INTEGER,
    type TEXT,                        -- 'poster', 'backdrop', 'thumbnail'
    FOREIGN KEY (title_id) REFERENCES titles(id)
);

-- User watch history
CREATE TABLE watch_history (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    user_id INTEGER NOT NULL,
    title_id INTEGER NOT NULL,
    progress_seconds INTEGER DEFAULT 0,
    completed BOOLEAN DEFAULT FALSE,
    last_watched TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (title_id) REFERENCES titles(id)
);

-- User saved content (My List)
CREATE TABLE user_lists (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    user_id INTEGER NOT NULL,
    title_id INTEGER NOT NULL,
    list_type TEXT,                      -- 'my_list', 'watchlist'
    added_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (title_id) REFERENCES titles(id)
);
```

### Key Syntax Decisions

1. **`INTEGER PRIMARY KEY AUTOINCREMENT`**
   - Auto-incrementing primary key
   - SQLite-specific syntax
   - In MySQL/PostgreSQL: `BIGINT AUTO_INCREMENT` or `SERIAL`

2. **`TEXT NOT NULL UNIQUE`**
   - Text columns use TEXT type (no size limit in SQLite)
   - NOT NULL prevents null values
   - UNIQUE ensures no duplicates

3. **Foreign Keys**
   ```sql
   FOREIGN KEY (title_id) REFERENCES titles(id)
   ```
   - Establishes relationships between tables
   - Enables referential integrity

4. **Timestamps**
   ```sql
   created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
   ```
   - Auto-populates creation time
   - No application code needed

---

## Entity Layer

### Title Entity

```java
public class Title {
    private Long id;
    private String type;          // 'movie' or 'show'
    private String title;
    private String synopsis;
    private Integer releaseYear;
    private Double rating;       // 0.0 - 10.0
    private List<Category> categories;
    private List<Artwork> artworks;
    
    // Getters and setters
    // Business methods
    public boolean isMovie() { return "movie".equals(type); }
    public boolean isShow() { return "show".equals(type); }
}
```

### Syntax Decisions

1. **Plain Java Classes (POJOs)**
   ```java
   public class Title { }
   ```
   - No frameworks needed
   - Plain Old Java Objects
   - Can be serialized to JSON easily

2. **Wrapper Types for Nullability**
   ```java
   private Long id;       // Long (object) instead of long (primitive)
   private Double rating;   // Double instead of double
   ```
   - Allows null values (unknown/optional)
   - Matches SQL NULL semantics

3. **Collections as Fields**
   ```java
   private List<Category> categories;
   private List<Artwork> artworks;
   ```
   - One-to-many relationships
   - Initialized by caller, not in constructor

4. **Business Methods**
   ```java
   public boolean isMovie() { return "movie".equals(type); }
   public boolean isShow() { return "show".equals(type); }
   ```
   - Encapsulates type checking logic
   - More readable than string comparisons

---

## Repository Layer

### TitleRepository

```java
@Repository
public class TitleRepository {
    
    private final JdbcTemplate jdbcTemplate;
    
    public TitleRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    
    private static final RowMapper<Title> TITLE_ROW_MAPPER = (rs, rowNum) -> {
        Title title = new Title();
        title.setId(rs.getLong("id"));
        title.setType(rs.getString("type"));
        title.setTitle(rs.getString("title"));
        // ... more mappings
        return title;
    };
}
```

### Key Patterns

1. **JdbcTemplate**
   ```java
   private final JdbcTemplate jdbcTemplate;
   ```
   - Spring's JDBC abstraction
   - Handles connection management
   - Reduces boilerplate code

2. **RowMapper**
   ```java
   private static final RowMapper<Title> TITLE_ROW_MAPPER = (rs, rowNum) -> { ... };
   ```
   - Converts ResultSet to Domain Object
   - Lambda syntax (Java 8+)
   - Called for each row

3. **Static RowMapper**
   ```java
   private static final RowMapper<Title> TITLE_ROW_MAPPER = ...
   ```
   - static = one instance, not one per repository
   - Final = immutable reference

### Query Methods

```java
public List<Title> search(String query, int limit) {
    String searchPattern = "%" + query + "%";
    return jdbcTemplate.query(
        "SELECT DISTINCT t.* FROM titles t " +
        "LEFT JOIN title_categories tc ON t.id = tc.title_id " +
        "LEFT JOIN categories c ON tc.category_id = c.id " +
        "WHERE t.title LIKE ? OR t.synopsis LIKE ? OR c.name LIKE ? " +
        "ORDER BY t.rating DESC " +
        "LIMIT ?",
        TITLE_ROW_MAPPER,
        searchPattern, searchPattern, searchPattern, limit
    );
}
```

**SQL Syntax Explained:**
- **LIKE with wildcards** - `%query%` matches anywhere in text
- **LEFT JOIN** - Include titles without categories
- **DISTINCT** - Avoid duplicate rows
- **ORDER BY rating DESC** - Highest rated first
- **LIMIT** - Restrict results

---

## Service Layer

### SearchService

```java
@Service
public class SearchService {
    
    private final TitleRepository titleRepository;
    private final CategoryRepository categoryRepository;
    private final ArtworkRepository artworkRepository;
    
    public SearchService(TitleRepository titleRepository,
                        CategoryRepository categoryRepository,
                        ArtworkRepository artworkRepository) {
        this.titleRepository = titleRepository;
        this.categoryRepository = categoryRepository;
        this.artworkRepository = artworkRepository;
    }
    
    public List<Title> search(String query, int limit) {
        if (query == null || query.trim().isEmpty()) {
            return List.of();    // Return empty list, not null
        }
        if (limit <= 0) {
            limit = 20;        // Default limit
        }
        return titleRepository.search(query.trim(), limit);
    }
}
```

### Design Decisions

1. **@Service Annotation**
   ```java
   @Service
   ```
   - Marks class as Spring-managed bean
   - Auto-detected by component scanning

2. **Constructor Injection**
   ```java
   public SearchService(TitleRepository titleRepository, ...)
   ```
   - Dependencies injected via constructor
   - Immutable after construction
   - Easier testing (can mock)

3. **Input Validation**
   ```java
   if (query == null || query.trim().isEmpty()) {
       return List.of();
   }
   ```
   - Guard clauses prevent invalid queries
   - Return empty list (not null) for clean API

4. **Default Values**
   ```java
   if (limit <= 0) {
       limit = 20;
   }
   ```
   - Sanitize input
   - Prevent negative limits

---

## API Layer

### REST Controller

```java
@RestController
@RequestMapping("/api")
public class DiscoveryRestController {
    
    private final SearchService searchService;
    private final RecommendationService recommendationService;
    private final UserPreferenceService userPreferenceService;
    private final MediaService mediaService;
    
    @GetMapping("/search")
    public ResponseEntity<List<Title>> search(
            @RequestParam String q, 
            @RequestParam(defaultValue = "20") int limit) {
        return ResponseEntity.ok(searchService.search(q, limit));
    }
    
    @GetMapping("/trending")
    public ResponseEntity<List<Title>> trending(
            @RequestParam(defaultValue = "20") int limit) {
        return ResponseEntity.ok(recommendationService.getTrending(limit));
    }
}
```

### Syntax Explained

1. **@RestController**
   ```java
   @RestController
   ```
   - Combines @Controller + @ResponseBody
   - Auto-serializes return to JSON

2. **@RequestMapping**
   ```java
   @RequestMapping("/api")
   ```
   - Base path for all endpoints
   - All endpoints under /api/*

3. **@GetMapping**
   ```java
   @GetMapping("/search")
   ```
   - HTTP GET method
   - Browser-friendly

4. **@RequestParam**
   ```java
   @RequestParam String q,
   @RequestParam(defaultValue = "20") int limit
   ```
   - Maps query parameters
   - defaultValue provides fallback

5. **ResponseEntity**
   ```java
   ResponseEntity.ok(searchService.search(q, limit))
   ```
   - HTTP 200 with body
   - Type-safe response codes

---

## GraphQL Schema

### Schema Definition

```graphql
type Query {
    searchTitles(query: String!, limit: Int): [Title!]!
    browseByCategory(category: String!, limit: Int): [Title!]!
    getTitle(id: ID!): Title
    getTrending(limit: Int): [Title!]!
    getRecommendations(userId: ID, limit: Int): [Title!]!
    getSimilarTitles(titleId: ID!, limit: Int): [Title!]!
}

type Title {
    id: ID!
    title: String!
    type: String!
    synopsis: String
    releaseYear: Int
    rating: Float
    categories: [Category!]!
    artworks(type: String): [Artwork!]!
}

type Category {
    id: ID!
    name: String!
}

type Artwork {
    id: ID!
    url: String!
    width: Int
    height: Int
    type: String
}

type Mutation {
    addToMyList(userId: ID!, titleId: ID!): Boolean!
    removeFromMyList(userId: ID!, titleId: ID!): Boolean!
    updateWatchProgress(userId: ID!, titleId: ID!, progressSeconds: Int!): Boolean!
    markAsCompleted(userId: ID!, titleId: ID!): Boolean!
}
```

### Type System

1. **Scalar Types**
   - `ID` - Unique identifier (often String or Int)
   - `String` - Text
   - `Int` - 32-bit integer
   - `Float` - Decimal number
   - `Boolean` - true/false

2. **Nullability Markers**
   - `String` - Nullable String
   - `String!` - Non-nullable (required)

3. **List Types**
   - `[Title]` - Nullable list containing Title
   - `[Title!]!` - Non-nullable list with non-null items

### GraphQL Resolver

```java
@Controller
public class DiscoveryQueryResolver {
    
    @QueryMapping
    public List<Title> searchTitles(
            @Argument String query, 
            @Argument Integer limit) {
        return searchService.search(query, limit != null ? limit : 20);
    }
    
    @QueryMapping
    public Title getTitle(@Argument Long id) {
        return searchService.getTitleById(id);
    }
}
```

**Syntax:**
- `@QueryMapping` - GraphQL query handler
- `@Argument` - GraphQL argument (like @RequestParam)
- `@MutationMapping` - For mutations

---

## Key Design Decisions

### 1. Layered Architecture

```
┌─────────────────────────────────────┐
│           API Layer                 │
│   REST Controllers + GraphQL        │
├─────────────────────────────────────┤
│         Service Layer               │
│   Business Logic                  │
├─────────────────────────────────────┤
│        Repository Layer             │
│   Data Access                    │
├─────────────────────────────────────┤
│         Entity Layer              │
│   Domain Models                 │
└─────────────────────────────────────┘
```

**Why?**
- Clear separation of concerns
- Each layer has single responsibility
- Testable independently

### 2. Why Not Use Spring Data JPA?

```java
// We used JdbcTemplate
@Repository
public class TitleRepository {
    private final JdbcTemplate jdbcTemplate;
}
```

**Reasons:**
- Learning SQL explicitly
- Direct control over queries
- Less abstraction/hidden magic
- Better understanding of databases

**In production, you might use Spring Data JPA:**
```java
@Repository
public interface TitleRepository extends JpaRepository<Title, Long> {
}
```

### 3. SQLite Syntax Limitations

We learned SQLite doesn't support:
```sql
-- Multi-row INSERT (NOT SUPPORTED)
INSERT INTO titles VALUES (...), (...), (...)

-- Supported (one at a time)
INSERT INTO titles VALUES (...);
INSERT INTO titles VALUES (...);
```

### 4. Why OR IGNORE?

```sql
INSERT OR IGNORE INTO categories (name) VALUES ('Action');
```

- Prevents duplicate errors on re-runs
- Idempotent data scripts
- Safe for development/testing

### 5. GraphQL vs REST

| Aspect | REST | GraphQL |
|--------|------|---------|
| Endpoints | Multiple | Single |
| Data | Fixed | Flexible |
| Over-fetching | Common | Avoided |
| Versioning | New endpoints | Same endpoint |

**GraphQL Advantage for Discovery:**
- Single query can fetch title + categories + artwork
- Client can specify exactly what it needs

---

## Summary

### What We Learned

1. **Project Structure** - Standard Java package organization
2. **Database Design** - Schema, foreign keys, relationships
3. **Entity Layer** - POJOs with business methods
4. **Repository Layer** - JdbcTemplate with RowMapper
5. **Service Layer** - Input validation, defaults
6. **API Layer** - REST + GraphQL
7. **SQLite Specifics** - Syntax limitations

### For Your Next Application

1. **Start with schema** - Design database first
2. **Layer your code** - Separate concerns
3. **Use constructor injection** - Testable code
4. **Validate inputs** - Guard clauses
5. **Return empty collections** - Not null
6. **Document your decisions** - Future you will thank you

---

## References

- [Spring Modulith](https://spring.io/projects/spring-modulith)
- [Spring GraphQL](https://spring.io/projects/spring-graphql)
- [SQLite Documentation](https://www.sqlite.org/doc.html)
- [Spring JDBC](https://docs.spring.io/spring-framework/docs/current/javadoc-api/org/springframework/jdbc/core/JdbcTemplate.html)
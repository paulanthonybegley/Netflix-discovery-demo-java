# Netflix Discovery Educational Plan

## Overview

This educational plan teaches the **Discovery** use case from Netflix's Java architecture - specifically how users browse, search, and discover content to watch. This corresponds to **Path One** in the Netflix Java 2026 video, where users explore the catalog to find their next show.

### What's Excluded
- **Path Two (Streaming)** - Video playback via Open Connect CDN is excluded
- **Microservices** - We use Spring Modulith instead
- **Distributed databases** - We use SQLite for simplicity

---

## Architecture Overview

```
┌─────────────────────────────────────────────────┐
│                  Client                         │
│            (GraphQL Queries)                    │
└─────────────────┬───────────────────────────────┘
                  │
                  ▼
┌─────────────────────────────────────────────────┐
│            Spring Modulith Application           │
│  ┌─────────────────────────────────────────┐   │
│  │         API Layer (GraphQL)              │   │
│  └─────────────────────────────────────────┘   │
│  ┌─────────────────────────────────────────┐   │
│  │    Module: Content Discovery             │   │
│  │    - SearchService                     │   │
│  │    - RecommendationService             │   │
│  │    - CatalogService                   │   │
│  └─────────────────────────────────────────┘   │
│  ┌─────────────────────────────────────────┐   │
│  │    Module: User Preferences              │   │
│  │    - WatchHistoryService               │   │
│  │    - PersonalizationService           │   │
│  └─────────────────────────────────────────┘   │
│  ┌─────────────────────────────────────────┐   │
│  │    Module: Media                       │   │
│  │    - TitleService                     │   │
│  │    - ArtworkService                   │   │
│  └─────────────────────────────────────────┘   │
│  ┌─────────────────────────────────────────┐   │
│  │         Infrastructure                  │   │
│  │         (SQLite Database)               │   │
│  └─────────────────────────────────────────┘   │
└─────────────────────────────────────────────────┘
```

---

## Learning Modules

### Module 1: Project Setup
- Initialize Spring Boot project with Spring Modulith
- Configure SQLite database
- Set up GraphQL with Spring GraphQL (DGS-like pattern)
- Basic project structure with module划分

### Module 2: Data Model (SQLite)
- **Titles table**: movies/shows with metadata
- **Categories table**: genres, categories
- **Artwork table**: thumbnails, posters
- **UserPreferences table**: user settings
- **WatchHistory table**: viewing history
- **TitleCategory junction table**: many-to-many relationship

### Module 3: Content Discovery Module
- **SearchService**: Full-text search on titles, descriptions
- **BrowseService**: Browse by category, trending, new releases
- **FilterService**: Filter by genre, year, rating

### Module 4: Recommendations Module
- **RecommendationService**: Personalized recommendations based on watch history
- **TrendingService**: Currently popular content
- **SimilarTitlesService**: "Because you watched X" functionality

### Module 5: User Preferences Module
- **WatchHistoryService**: Track what user has watched
- **PersonalizationService**: User preferences, continue watching
- **MyListService**: User's saved/favorite content

### Module 6: Media Metadata Module
- **TitleService**: Title details, cast, synopsis
- **ArtworkService**: Posters, thumbnails
- **SearchIndexService**: Search optimization

### Module 7: GraphQL API Layer
- Define schema for discovery queries
- Implement resolvers for:
  - `lolomo` (list of lists of movies)
  - `searchTitles`
  - `getTitleDetails`
  - `getRecommendations`

---

## Database Schema (SQLite)

```sql
-- Titles (movies and shows)
CREATE TABLE titles (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    type TEXT NOT NULL, -- 'movie' or 'show'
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

-- Title-Category relationship
CREATE TABLE title_categories (
    title_id INTEGER,
    category_id INTEGER,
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
    type TEXT, -- 'poster', 'thumbnail', 'backdrop'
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

-- User preferences/saved content
CREATE TABLE user_lists (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    user_id INTEGER NOT NULL,
    title_id INTEGER NOT NULL,
    list_type TEXT, -- 'my_list', 'watchlist'
    added_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (title_id) REFERENCES titles(id)
);
```

---

## Key Implementations

### 1. Search Implementation
- SQLite FTS5 for full-text search
- Search across title, synopsis, category names

### 2. Recommendation Logic
- Simple collaborative filtering based on watch history
- "Trending" = most watched in last 30 days

### 3. GraphQL Schema
```graphql
type Query {
    lolomo: [TitleRow!]!
    searchTitles(query: String!, limit: Int): [Title!]!
    getTitle(id: ID!): Title
    getRecommendations(userId: ID!): [Title!]!
    getTrending: [Title!]!
}

type Title {
    id: ID!
    title: String!
    synopsis: String
    releaseYear: Int
    rating: Float
    categories: [Category!]!
    artwork(type: String): [Artwork!]
}

type TitleRow {
    rowTitle: String!
    titles: [Title!]!
}
```

---

## Technology Stack

| Component | Technology |
|-----------|------------|
| Framework | Spring Boot 3.x with Spring Modulith |
| Database | SQLite |
| API | Spring GraphQL (GraphQL over HTTP) |
| Build | Maven/Gradle |
| Java Version | 21+ (virtual threads) |

---

## Comparison: Netflix vs Our Implementation

| Aspect | Netflix (Video) | Our Implementation |
|--------|-----------------|------------------|
| Architecture | 3000+ Microservices | Single Spring Modulith |
| Database | Distributed (Cassandra, etc.) | SQLite (single file) |
| Service Discovery | Eureka | Not needed (single app) |
| Communication | gRPC, DGS/GraphQL | Spring GraphQL |
| Deployment | Multi-region AWS | Local/Simple |

---

## Learning Outcomes

After completing this plan, you will understand:

1. **How content discovery works** - Search, browse, recommendations
2. **Spring Modulith architecture** - Modular monolith design
3. **SQLite with Spring** - JDBC/Flattened complexity
4. **GraphQL APIs** - Flexible data fetching patterns
5. **Recommendation basics** - Simple personalized content

---

## References

- Netflix Java 2026: https://www.youtube.com/watch?v=ucJTPda_zx0
- Spring Modulith: https://spring.io/projects/spring-modulith
- Spring GraphQL: https://spring.io/projects/spring-graphql
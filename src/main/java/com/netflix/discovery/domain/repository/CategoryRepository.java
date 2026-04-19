package com.netflix.discovery.domain.repository;

import com.netflix.discovery.domain.entity.Category;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CategoryRepository {

    private final JdbcTemplate jdbcTemplate;

    public CategoryRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final RowMapper<Category> CATEGORY_ROW_MAPPER = (rs, rowNum) -> {
        Category category = new Category();
        category.setId(rs.getLong("id"));
        category.setName(rs.getString("name"));
        return category;
    };

    public List<Category> findAll() {
        return jdbcTemplate.query("SELECT * FROM categories ORDER BY name", CATEGORY_ROW_MAPPER);
    }

    public Category findById(Long id) {
        return jdbcTemplate.queryForObject(
            "SELECT * FROM categories WHERE id = ?",
            CATEGORY_ROW_MAPPER,
            id
        );
    }

    public Category findByName(String name) {
        return jdbcTemplate.queryForObject(
            "SELECT * FROM categories WHERE name = ?",
            CATEGORY_ROW_MAPPER,
            name
        );
    }

    public List<Category> findByTitleId(Long titleId) {
        return jdbcTemplate.query(
            "SELECT c.* FROM categories c " +
            "JOIN title_categories tc ON c.id = tc.category_id " +
            "WHERE tc.title_id = ?",
            CATEGORY_ROW_MAPPER,
            titleId
        );
    }

    public void save(Category category) {
        jdbcTemplate.update(
            "INSERT INTO categories (name) VALUES (?)",
            category.getName()
        );
    }

    public void addTitleCategory(Long titleId, Long categoryId) {
        jdbcTemplate.update(
            "INSERT OR IGNORE INTO title_categories (title_id, category_id) VALUES (?, ?)",
            titleId, categoryId
        );
    }
}
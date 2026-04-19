package com.netflix.discovery.domain.repository;

import com.netflix.discovery.domain.entity.Title;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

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
        title.setSynopsis(rs.getString("synopsis"));
        title.setReleaseYear(rs.getInt("release_year"));
        title.setRating(rs.getDouble("rating"));
        return title;
    };

    public List<Title> findAll() {
        return jdbcTemplate.query("SELECT * FROM titles", TITLE_ROW_MAPPER);
    }

    public Title findById(Long id) {
        return jdbcTemplate.queryForObject(
            "SELECT * FROM titles WHERE id = ?",
            TITLE_ROW_MAPPER,
            id
        );
    }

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

    public List<Title> findByCategory(String categoryName, int limit) {
        return jdbcTemplate.query(
            "SELECT t.* FROM titles t " +
            "JOIN title_categories tc ON t.id = tc.title_id " +
            "JOIN categories c ON tc.category_id = c.id " +
            "WHERE c.name = ? " +
            "ORDER BY t.rating DESC " +
            "LIMIT ?",
            TITLE_ROW_MAPPER,
            categoryName, limit
        );
    }

    public List<Title> findTrending(int limit) {
        return jdbcTemplate.query(
            "SELECT t.*, COUNT(wh.id) as watch_count FROM titles t " +
            "LEFT JOIN watch_history wh ON t.id = wh.title_id " +
            "WHERE wh.last_watched > datetime('now', '-30 days') " +
            "GROUP BY t.id " +
            "ORDER BY watch_count DESC " +
            "LIMIT ?",
            TITLE_ROW_MAPPER,
            limit
        );
    }

    public List<Title> findByRating(int limit) {
        return jdbcTemplate.query(
            "SELECT * FROM titles ORDER BY rating DESC LIMIT ?",
            TITLE_ROW_MAPPER,
            limit
        );
    }

    public List<Title> findByYear(int year, int limit) {
        return jdbcTemplate.query(
            "SELECT * FROM titles WHERE release_year = ? ORDER BY rating DESC LIMIT ?",
            TITLE_ROW_MAPPER,
            year, limit
        );
    }

    public void save(Title title) {
        if (title.getId() == null) {
            jdbcTemplate.update(
                "INSERT INTO titles (type, title, synopsis, release_year, rating) VALUES (?, ?, ?, ?, ?)",
                title.getType(), title.getTitle(), title.getSynopsis(), title.getReleaseYear(), title.getRating()
            );
        } else {
            jdbcTemplate.update(
                "UPDATE titles SET type = ?, title = ?, synopsis = ?, release_year = ?, rating = ? WHERE id = ?",
                title.getType(), title.getTitle(), title.getSynopsis(), title.getReleaseYear(), title.getRating(), title.getId()
            );
        }
    }

    public void deleteById(Long id) {
        jdbcTemplate.update("DELETE FROM titles WHERE id = ?", id);
    }

    public long count() {
        return jdbcTemplate.queryForObject("SELECT COUNT(*) FROM titles", Long.class);
    }
}
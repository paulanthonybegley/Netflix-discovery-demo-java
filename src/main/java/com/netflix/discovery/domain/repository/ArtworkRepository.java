package com.netflix.discovery.domain.repository;

import com.netflix.discovery.domain.entity.Artwork;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ArtworkRepository {

    private final JdbcTemplate jdbcTemplate;

    public ArtworkRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final RowMapper<Artwork> ARTWORK_ROW_MAPPER = (rs, rowNum) -> {
        Artwork artwork = new Artwork();
        artwork.setId(rs.getLong("id"));
        artwork.setTitleId(rs.getLong("title_id"));
        artwork.setUrl(rs.getString("url"));
        artwork.setWidth(rs.getInt("width"));
        artwork.setHeight(rs.getInt("height"));
        artwork.setType(rs.getString("type"));
        return artwork;
    };

    public List<Artwork> findAll() {
        return jdbcTemplate.query("SELECT * FROM artwork", ARTWORK_ROW_MAPPER);
    }

    public Artwork findById(Long id) {
        return jdbcTemplate.queryForObject(
            "SELECT * FROM artwork WHERE id = ?",
            ARTWORK_ROW_MAPPER,
            id
        );
    }

    public List<Artwork> findByTitleId(Long titleId) {
        return jdbcTemplate.query(
            "SELECT * FROM artwork WHERE title_id = ?",
            ARTWORK_ROW_MAPPER,
            titleId
        );
    }

    public List<Artwork> findByTitleIdAndType(Long titleId, String type) {
        return jdbcTemplate.query(
            "SELECT * FROM artwork WHERE title_id = ? AND type = ?",
            ARTWORK_ROW_MAPPER,
            titleId, type
        );
    }

    public void save(Artwork artwork) {
        jdbcTemplate.update(
            "INSERT INTO artwork (title_id, url, width, height, type) VALUES (?, ?, ?, ?, ?)",
            artwork.getTitleId(), artwork.getUrl(), artwork.getWidth(), artwork.getHeight(), artwork.getType()
        );
    }

    public void deleteById(Long id) {
        jdbcTemplate.update("DELETE FROM artwork WHERE id = ?", id);
    }
}
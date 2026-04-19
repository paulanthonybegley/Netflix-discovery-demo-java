package com.netflix.discovery.domain.repository;

import com.netflix.discovery.domain.entity.WatchHistory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class WatchHistoryRepository {

    private final JdbcTemplate jdbcTemplate;

    public WatchHistoryRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final RowMapper<WatchHistory> WATCH_HISTORY_ROW_MAPPER = (rs, rowNum) -> {
        WatchHistory wh = new WatchHistory();
        wh.setId(rs.getLong("id"));
        wh.setUserId(rs.getLong("user_id"));
        wh.setTitleId(rs.getLong("title_id"));
        wh.setProgressSeconds(rs.getInt("progress_seconds"));
        wh.setCompleted(rs.getBoolean("completed"));
        return wh;
    };

    public List<WatchHistory> findAll() {
        return jdbcTemplate.query("SELECT * FROM watch_history", WATCH_HISTORY_ROW_MAPPER);
    }

    public List<WatchHistory> findByUserId(Long userId) {
        return jdbcTemplate.query(
            "SELECT * FROM watch_history WHERE user_id = ? ORDER BY last_watched DESC",
            WATCH_HISTORY_ROW_MAPPER,
            userId
        );
    }

    public WatchHistory findByUserIdAndTitleId(Long userId, Long titleId) {
        return jdbcTemplate.queryForObject(
            "SELECT * FROM watch_history WHERE user_id = ? AND title_id = ?",
            WATCH_HISTORY_ROW_MAPPER,
            userId, titleId
        );
    }

    public List<Long> findWatchedTitleIdsByUserId(Long userId) {
        return jdbcTemplate.queryForList(
            "SELECT title_id FROM watch_history WHERE user_id = ?",
            Long.class,
            userId
        );
    }

    public List<Long> findTrendingTitleIds(int days, int limit) {
        return jdbcTemplate.queryForList(
            "SELECT title_id, COUNT(*) as cnt FROM watch_history " +
            "WHERE last_watched > datetime('now', '-" + days + " days') " +
            "GROUP BY title_id ORDER BY cnt DESC LIMIT ?",
            Long.class,
            limit
        );
    }

    public void save(WatchHistory watchHistory) {
        if (watchHistory.getId() == null) {
            jdbcTemplate.update(
                "INSERT INTO watch_history (user_id, title_id, progress_seconds, completed) VALUES (?, ?, ?, ?)",
                watchHistory.getUserId(), watchHistory.getTitleId(), 
                watchHistory.getProgressSeconds(), watchHistory.isCompleted()
            );
        } else {
            jdbcTemplate.update(
                "UPDATE watch_history SET progress_seconds = ?, completed = ?, last_watched = CURRENT_TIMESTAMP WHERE user_id = ? AND title_id = ?",
                watchHistory.getProgressSeconds(), watchHistory.isCompleted(),
                watchHistory.getUserId(), watchHistory.getTitleId()
            );
        }
    }

    public void deleteById(Long id) {
        jdbcTemplate.update("DELETE FROM watch_history WHERE id = ?", id);
    }
}
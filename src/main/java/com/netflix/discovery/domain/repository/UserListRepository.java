package com.netflix.discovery.domain.repository;

import com.netflix.discovery.domain.entity.UserList;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserListRepository {

    private final JdbcTemplate jdbcTemplate;

    public UserListRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final RowMapper<UserList> USER_LIST_ROW_MAPPER = (rs, rowNum) -> {
        UserList ul = new UserList();
        ul.setId(rs.getLong("id"));
        ul.setUserId(rs.getLong("user_id"));
        ul.setTitleId(rs.getLong("title_id"));
        ul.setListType(rs.getString("list_type"));
        return ul;
    };

    public List<UserList> findAll() {
        return jdbcTemplate.query("SELECT * FROM user_lists", USER_LIST_ROW_MAPPER);
    }

    public List<UserList> findByUserId(Long userId) {
        return jdbcTemplate.query(
            "SELECT * FROM user_lists WHERE user_id = ? ORDER BY added_at DESC",
            USER_LIST_ROW_MAPPER,
            userId
        );
    }

    public List<UserList> findByUserIdAndListType(Long userId, String listType) {
        return jdbcTemplate.query(
            "SELECT * FROM user_lists WHERE user_id = ? AND list_type = ? ORDER BY added_at DESC",
            USER_LIST_ROW_MAPPER,
            userId, listType
        );
    }

    public boolean exists(Long userId, Long titleId, String listType) {
        Integer count = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM user_lists WHERE user_id = ? AND title_id = ? AND list_type = ?",
            Integer.class,
            userId, titleId, listType
        );
        return count != null && count > 0;
    }

    public void save(UserList userList) {
        jdbcTemplate.update(
            "INSERT INTO user_lists (user_id, title_id, list_type) VALUES (?, ?, ?)",
            userList.getUserId(), userList.getTitleId(), userList.getListType()
        );
    }

    public void delete(Long userId, Long titleId, String listType) {
        jdbcTemplate.update(
            "DELETE FROM user_lists WHERE user_id = ? AND title_id = ? AND list_type = ?",
            userId, titleId, listType
        );
    }

    public void deleteById(Long id) {
        jdbcTemplate.update("DELETE FROM user_lists WHERE id = ?", id);
    }
}
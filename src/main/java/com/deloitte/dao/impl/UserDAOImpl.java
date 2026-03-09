package com.deloitte.dao.impl;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import com.deloitte.dao.UserDAO;
import com.deloitte.model.User;
import com.deloitte.util.DBQueries;  

@Repository
public class UserDAOImpl implements UserDAO {

    private final JdbcTemplate jdbcTemplate;

    public UserDAOImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /**
     * RowMapper to convert ResultSet to User object
     */
    private static class UserRowMapper implements RowMapper<User> {
        @Override
        public User mapRow(ResultSet rs, int rowNum) throws SQLException {
            User user = new User();
            user.setUserId(rs.getLong("user_id"));
            user.setEmail(rs.getString("email"));
            user.setPassword(rs.getString("password"));
            user.setRole(rs.getString("role"));
            return user;
        }
    }

    @Override
    public Optional<User> findByEmail(String email) {
         
        try {
            User user = jdbcTemplate.queryForObject(
                DBQueries.USER_FIND_BY_EMAIL, 
                new UserRowMapper(), 
                email
            );
            return Optional.ofNullable(user);
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }

    @Override
    public Optional<User> findById(Long userId) {
         
        try {
            User user = jdbcTemplate.queryForObject(
                DBQueries.USER_FIND_BY_ID, 
                new UserRowMapper(), 
                userId
            );
            return Optional.ofNullable(user);
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }

    @Override
    public List<User> findAll() {
         
        return jdbcTemplate.query(DBQueries.USER_FIND_ALL, new UserRowMapper());
    }

    @Override
    public Long save(User user) {
         
        KeyHolder keyHolder = new GeneratedKeyHolder(); // auto generated ids
        
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(
                DBQueries.USER_INSERT, 
                new String[] {"user_id"}
            );
            ps.setString(1, user.getEmail());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getRole());
            return ps;
        }, keyHolder);
        
        return keyHolder.getKey().longValue();
    }

    @Override
    public int update(User user) {
         
        return jdbcTemplate.update(
            DBQueries.USER_UPDATE,
            user.getEmail(),
            user.getPassword(),
            user.getRole(),
            user.getUserId()
        );
    }

    @Override
    public int deleteById(Long userId) {
         
        return jdbcTemplate.update(DBQueries.USER_DELETE_BY_ID, userId);
    }

    @Override
    public boolean existsByEmail(String email) {
         
        Integer count = jdbcTemplate.queryForObject(
            DBQueries.USER_EXISTS_BY_EMAIL, 
            Integer.class, 
            email
        );
        return count != null && count > 0;
    }
}

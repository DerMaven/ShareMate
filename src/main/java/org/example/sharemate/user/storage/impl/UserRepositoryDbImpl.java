package org.example.sharemate.user.storage.impl;

import lombok.RequiredArgsConstructor;
import org.example.sharemate.user.User;
import org.example.sharemate.user.UserUpdateRequest;
import org.example.sharemate.user.storage.UserRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Primary
@Repository("userDbRepository")
@RequiredArgsConstructor
public class UserRepositoryDbImpl implements UserRepository {
    private final JdbcTemplate jdbcTemplate;
    private static Integer idCounter = 0;


    @Override
    public void save(User user) {
        String sql = "insert into users (id, name, email) values (?, ?, ?)";
        Integer id = generateId();
        jdbcTemplate.update(sql, id, user.getName(), user.getEmail());
    }

    @Override
    public User getById(Integer id) {
        String sql = "select * from users where id = ?";
        SqlRowSet usersRows = jdbcTemplate.queryForRowSet(sql, id);

        if (usersRows.next()) {
            User user = new User(
                usersRows.getInt("id"),
                usersRows.getString("name"),
                usersRows.getString("email")
            );

            return Optional.of(user).get();
        } else {
            return null;
        }
    }

    @Override
    public List<User> getAll() {
        String sql = "select * from users";
        SqlRowSet usersRows = jdbcTemplate.queryForRowSet(sql);
        List<User> users = new ArrayList<>();

        if (usersRows.next()) {
            User user = new User(
                    usersRows.getInt("id"),
                    usersRows.getString("name"),
                    usersRows.getString("email")
            );

            users.add(user);
        } else {
            return new ArrayList<>();
        }
        return users;
    }

    @Override
    public void update(Integer id, UserUpdateRequest user) {

    }

    @Override
    public void delete(User user) {

    }

    private static User UserRowMapper(ResultSet rs, int rowNum) throws SQLException {
        return new User(
                Integer.parseInt(rs.getString("id")),
                rs.getString("name"),
                rs.getString("email")
        );
    }

    private Integer generateId() {
        return ++idCounter;
    }
}

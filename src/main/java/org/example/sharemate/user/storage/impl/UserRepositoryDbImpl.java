package org.example.sharemate.user.storage.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.sharemate.user.User;
import org.example.sharemate.user.UserUpdateRequest;
import org.example.sharemate.user.exception.InvalidUserEmailException;
import org.example.sharemate.user.exception.UserNotFoundException;
import org.example.sharemate.user.exception.UserWithRequestedEmailExists;
import org.example.sharemate.user.exception.UserWithRequestedNameExists;
import org.example.sharemate.user.storage.UserRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;
import java.util.regex.Pattern;

@Slf4j
@Primary
@Repository("userDbRepository")
@RequiredArgsConstructor
public class UserRepositoryDbImpl implements UserRepository {
    private final JdbcTemplate jdbcTemplate;
    private static Integer idCounter = 0;

    @Override
    public User save(User user) {
        String validationSql = "select * from users";
        List<User> users = jdbcTemplate.query(validationSql, UserRepositoryDbImpl::UserRowMapper);

        for (User existingUser : users) {
            if (Objects.equals(existingUser.getName(), user.getName())) {
                throw new UserWithRequestedNameExists("Пользователь с таким именем уже существует");
            }
            if (Objects.equals(existingUser.getEmail(), user.getEmail())) {
                throw new UserWithRequestedEmailExists("Пользователь с такой почтой уже существует");
            }
        }
        Integer id = generateId();
        String insertSql = "insert into users (id, name, email) values (?, ?, ?)";
        jdbcTemplate.update(insertSql, id, user.getName(), user.getEmail());
        user.setId(id);
        return user;
    }

    @Override
    public User getById(Integer id) {
        String sql = "select * from users where id = ?";
        List<User> userList = jdbcTemplate.query(sql, UserRepositoryDbImpl::UserRowMapper, id);

        if (!userList.isEmpty()) {
            return userList.getFirst();
        } else {
            throw new UserNotFoundException("Пользователь не был найден");
        }
    }

    @Override
    public List<User> getAll() {
        String sql = "select * from users";
        return jdbcTemplate.query(sql, UserRepositoryDbImpl::UserRowMapper);
    }

    @Override
    public void update(Integer id, UserUpdateRequest request) {
        String sql = "select * from users";
        List<User> users = jdbcTemplate.query(sql, UserRepositoryDbImpl::UserRowMapper);

        for (User user : users) {
            if (request.name().isPresent()) {
                if (Objects.equals(user.getName(), request.name().get())) {
                    throw new UserWithRequestedNameExists("Пользователь с таким именем уже существует");
                }
            }
            if (request.email().isPresent()) {
                if (Objects.equals(user.getEmail(), request.email().get())) {
                    throw new UserWithRequestedEmailExists("Пользователь с такой почтой уже существует");
                }
            }
        }

        User user = getById(id);
        Pattern emailPattern = Pattern.compile("^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,}$");
        if (request.email().isPresent()) {
            if (!emailPattern.matcher(request.email().get()).matches()) {
                throw new InvalidUserEmailException(String.format("Некорректный формат почты пользователя: %s", request.email()));
            }
            user.setEmail(request.email().get());
        }
        if (request.name().isPresent()) {
            user.setName(request.name().get());
        }
        String updateSql = "update users" +
                " set name = ?, email = ?" +
                " where id = ?";
        jdbcTemplate.update(updateSql, user.getName(), user.getEmail(), id);
    }

    @Override
    public void delete(User user) {
        String validationSql = "select * from users where id = ?";
        SqlRowSet usersRow = jdbcTemplate.queryForRowSet(validationSql, user.getId());

        if (usersRow.next()) {
            String sql = "delete from users where id = ?";
            jdbcTemplate.update(sql, user.getId());
        } else {
            throw new UserNotFoundException("Пользователь не был найден");
        }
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
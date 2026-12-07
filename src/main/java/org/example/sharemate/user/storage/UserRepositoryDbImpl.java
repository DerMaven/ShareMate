package org.example.sharemate.user.storage;

import lombok.RequiredArgsConstructor;
import org.example.sharemate.user.User;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Primary
@Repository("userDbRepository")
@RequiredArgsConstructor
public class UserRepositoryDbImpl implements UserRepository {
    private JdbcTemplate jdbcTemplate;

    @Override
    public User save(User user) {
        return user;
    }

    @Override
    public User getById(Integer id) {
        return null;
    }

    @Override
    public List<User> getAll() {
        return List.of();
    }

    @Override
    public User update(User request) {
        return null;
    }

    @Override
    public void delete(User user) {

    }
}

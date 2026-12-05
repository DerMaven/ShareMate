package org.example.sharemate.user.storage;

import lombok.RequiredArgsConstructor;
import org.example.sharemate.user.UpdateUserRequest;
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
    public void save(User user) {

    }

    @Override
    public User getById(Integer id) {
        return null;
    }

    @Override
    public User getByName(String username) {
        return null;
    }

    @Override
    public List<User> getMostGenerousUsers(Integer limit) {
        return List.of();
    }

    @Override
    public List<User> getAll(Integer limit, String sortField) {
        return List.of();
    }

    @Override
    public User update(UpdateUserRequest request) {
        return null;
    }

    @Override
    public void delete(User user) {

    }
}

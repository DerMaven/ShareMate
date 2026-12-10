package org.example.sharemate.user.storage;

import org.example.sharemate.user.User;
import org.example.sharemate.user.UserUpdateRequest;

import java.util.List;

public interface UserRepository {
    User save(User user);
    User getById(Integer id);
    List<User> getAll();
    void update(Integer id, UserUpdateRequest user);
    void delete(User user);
}

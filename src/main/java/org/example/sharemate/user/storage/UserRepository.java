package org.example.sharemate.user.storage;

import org.example.sharemate.user.User;
import org.example.sharemate.user.UserUpdateRequest;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository {
    User save(User user);
    User getById(Integer id);
    List<User> getAll();
    User update(User user);
    void delete(User user);
}

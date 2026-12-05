package org.example.sharemate.user.storage;

import org.example.sharemate.user.UpdateUserRequest;
import org.example.sharemate.user.User;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository {
    void save(User user);
    User getById(Integer id);
    User getByName(String username);
    List<User> getMostGenerousUsers(Integer limit);
    List<User> getAll(Integer limit, String sortField);
    User update(UpdateUserRequest user);
    void delete(User user);
}

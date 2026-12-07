package org.example.sharemate.user.storage;

import org.example.sharemate.user.exception.*;
import org.example.sharemate.user.User;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;

@Primary
@Repository("userInMemoryRepository")
public class UserRepositoryInMemoryImpl implements UserRepository {
    private HashMap<Integer, User> users = new HashMap<>();

    @Override
    public User save(User user) {
        for (User existingUser : users.values()) {
            if (existingUser.getEmail().equals(user.getEmail())) {
                throw new UserDuplicateEmailException("Пользователь с такой почтой существует");
            }
            if (existingUser.getName().equals(user.getName())) {
                throw new UserDuplicateNameException("Пользователь с таким именем существует");
            }
        }
        users.put(user.getId(), user);
        return user;
    }

    @Override
    public User getById(Integer id) {
        if (!users.containsKey(id)) {
            throw new UserNotFoundException("Пользователя не существует в памяти");
        }
        return users.get(id);
    }

    @Override
    public List<User> getAll() {
        return users.values().stream().toList();
    }

    @Override
    public User update(User request) {
        for (User existingUser : users.values()) {
            if (existingUser.getEmail().equals(request.getEmail()) && !request.getEmail().isBlank()) {
                throw new UserWithRequestedEmailExists("Пользователь с такой почтой существует");
            };
            if (existingUser.getName().equals(request.getName()) && !request.getName().isBlank()) {
                throw new UserWithRequestedNameExists("Пользователь с таким именем существует");
            }
        }
        User user = users.get(request.getId());
        if (!request.getEmail().isBlank()) {
            user.setEmail(request.getEmail());
        }
        if (!request.getName().isBlank())
            user.setName(request.getName());
        users.put(user.getId(), user);
        return user;
    }

    @Override
    public void delete(User user) {
        users.remove(user.getId());
    }
}

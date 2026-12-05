package org.example.sharemate.user.storage;

import org.example.sharemate.user.exception.*;
import org.example.sharemate.user.User;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;

@Repository("userInMemoryRepository")
public class UserRepositoryInMemoryImpl implements UserRepository {
    private HashMap<Integer, User> users = new HashMap<>();

    @Override
    public void save(User user) {
        if (user == null) {
            throw new UserIsNullException("Тело пользователя является пустым");
        }
        if (users.containsKey(user.getId())) {
            throw new UserExistsException("Пользователь существует в памяти");
        }
        if (user.getEmail() == null) {
            throw new UserNoEmailException("У пользователя нет почты");
        }
        if (user.getUsername().isBlank()) {
            throw new UserNoNameException("У пользователя нет имени");
        }
        for (User existingUser : users.values()) {
            if (existingUser.getEmail().equals(user.getEmail())) {
                throw new UserDuplicateEmailException("Пользователь с такой почтой существует");
            }
            if (existingUser.getUsername().equals(user.getUsername())) {
                throw new UserDuplicateNameException("Пользователь с таким именем существует");
            }
        }
        users.put(user.getId(), user);
    }

    @Override
    public User getById(Integer id) {
        if (!users.containsKey(id)) {
            throw new UserNotFoundException("Пользователя не существует в памяти");
        }
        return users.get(id);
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
    public User update(User user) {
        return null;
    }

    @Override
    public void delete(User user) {

    }
}

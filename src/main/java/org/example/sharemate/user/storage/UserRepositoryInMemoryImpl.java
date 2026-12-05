package org.example.sharemate.user.storage;

import org.example.sharemate.user.UpdateUserRequest;
import org.example.sharemate.user.exception.*;
import org.example.sharemate.user.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Comparator;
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
        if (username.isBlank()) {
            throw new UserNoNameException("Пользователь не найден");
        }
        for (User user : users.values()) {
            if (user.getUsername().equals(username)) return user;
        }
        return null;
    }

    @Override
    public List<User> getMostGenerousUsers(Integer limit) {
        // TODO after making item service
        return List.of();
    }

    @Override
    public List<User> getAll(Integer limit, String sortField) {
        UserRegisteredAtComparator comparator = new UserRegisteredAtComparator();

        return users.values().stream()
                .sorted(comparator)
                .limit(limit)
                .toList();
    }

    @Override
    public User update(UpdateUserRequest request) {
        if (!users.containsKey(request.id())) {
            throw new UserNotFoundException("Пользователь не найден");
        }
        for (User existingUser : users.values()) {
            if (existingUser.getEmail().equals(request.email()) && !request.email().isBlank()) {
                throw new UserWithRequestedEmailExists("Пользователь с такой почтой существует");
            };
            if (existingUser.getUsername().equals(request.username()) && !request.username().isBlank()) {
                throw new UserWithRequestedNameExists("Пользователь с таким именем существует");
            }
        }
        User user = users.get(request.id());
        if (!request.email().isBlank()) {
            user.setEmail(request.email());
        }
        if (!request.username().isBlank())
            user.setUsername(request.username());
        users.put(user.getId(), user);
        return user;
    }

    @Override
    public void delete(User user) {
        if (user == null) {
            throw new UserNotFoundException("Пользователь не найден");
        }
        if (!users.containsKey(user.getId())) {
            throw new UserNotFoundException("Пользователь не найден");
        }
        users.remove(user.getId());
    }
}

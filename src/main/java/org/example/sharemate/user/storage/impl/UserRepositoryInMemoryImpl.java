package org.example.sharemate.user.storage.impl;

import lombok.RequiredArgsConstructor;
import org.example.sharemate.user.UserUpdateRequest;
import org.example.sharemate.user.exception.*;
import org.example.sharemate.user.User;
import org.example.sharemate.user.storage.UserRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

@Primary
@Repository("userInMemoryRepository")
@RequiredArgsConstructor
public class UserRepositoryInMemoryImpl implements UserRepository {
    private final HashMap<Integer, User> users = new HashMap<>();
    private static Integer idCounter = 0;

    @Override
    public User save(User user) {
        for (User existingUser : users.values()) {
            if (existingUser.getEmail().equals(user.getEmail())) {
                throw new UserDuplicateEmailException("Пользователь с такой почтой существует");
            }
        }
        Integer id = generateId();
        users.put(id, user);
        user.setId(id);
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
    public void update(Integer id, UserUpdateRequest request) {
        for (User existingUser : users.values()) {
            if (request.email().isPresent()) {
                if (Objects.equals(existingUser.getEmail(), request.email().get())) {
                    throw new UserWithRequestedEmailExists("Пользователь с такой почтой существует");
                }
            }
            if (request.name().isPresent()) {
                if (Objects.equals(existingUser.getName(), request.name().get())) {
                    throw new UserWithRequestedNameExists("Пользователь с таким именем существует");
                }
            }
        }
        User user = users.get(id);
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
        users.put(user.getId(), user);
    }

    @Override
    public void delete(User user) {
        users.remove(user.getId());
    }

    private Integer generateId() {
        return ++idCounter;
    }
}

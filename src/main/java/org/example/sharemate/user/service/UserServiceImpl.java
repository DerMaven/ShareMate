package org.example.sharemate.user.service;

import lombok.RequiredArgsConstructor;
import org.example.sharemate.user.User;
import org.example.sharemate.user.UserCreateRequest;
import org.example.sharemate.user.UserUpdateRequest;
import org.example.sharemate.user.api.UserDto;
import org.example.sharemate.user.exception.*;
import org.example.sharemate.user.storage.UserRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    @Qualifier("userInMemoryRepository")
    private final UserRepository userRepository;
    private static Integer idCounter = 0;

    @Override
    public UserDto create(UserCreateRequest request) {
        if (request == null) {
            throw new UserIsNullException("Тело пользователя является пустым");
        }
        if (request.email() == null) {
            throw new UserNoEmailException("У пользователя нет почты");
        }
        if (request.name() == null) {
            throw new UserNoNameException("У пользователя нет имени");
        }
        User user = new User();
        Pattern emailPattern = Pattern.compile("^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,}$");
        if (emailPattern.matcher(request.email()).matches() && request.email() != null) {
            user.setEmail(request.email());
        } else {
            throw new InvalidUserEmailException(String.format("Пользователь ввёл неправильную почту: %s", request.email()));
        }
         user.setName(request.name());;
        return UserMapper.mapToDto(userRepository.save(user));
    }

    @Override
    public UserDto getDtoById(Integer id) {
        if (id == null) {
            throw new InvalidUserIdException("Указан неверный ID");
        }
        User user = userRepository.getById(id);
        return UserMapper.mapToDto(user);
    }

    public User getEntityById(Integer id) {
        if (id == null) {
            throw new InvalidUserIdException("Указан неверный ID");
        }
        return userRepository.getById(id);
    }

    @Override
    public List<UserDto> getAll() {
        return userRepository.getAll()
                .stream()
                .map(UserMapper::mapToDto)
                .toList();
    }

    @Override
    public UserDto update(Integer id, UserUpdateRequest request) {
        if (userRepository.getById(id) == null) {
            throw new UserNotFoundException("Пользователь не найден");
        }
        userRepository.update(id, request);
        return UserMapper.mapToDto(userRepository.getById(id));
    }

    @Override
    public void delete(Integer id) {
        if (id == null) {
            throw new UserNotFoundException("Пользователь не найден");
        }
        User user = userRepository.getById(id);
        if (user == null) {
            throw new UserNotFoundException("Пользователь не найден");
        }
        userRepository.delete(user);
    }

    public static class UserMapper {
        public static UserDto mapToDto(User user) {
            if (user == null) {
                return null;
            }
            return UserDto.builder()
                    .id(user.getId())
                    .name(user.getName())
                    .email(user.getEmail())
                    .build();
        }
    }
}

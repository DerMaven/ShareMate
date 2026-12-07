package org.example.sharemate.user.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.sharemate.user.User;
import org.example.sharemate.user.api.UserDto;
import org.example.sharemate.user.api.UserMapper;
import org.example.sharemate.user.exception.*;
import org.example.sharemate.user.storage.UserRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    @Qualifier("userInMemoryRepository")
    private final UserRepository userRepository;
    private final UserMapper mapper;

    @Override
    public UserDto create(UserDto dto) {
        if (dto == null) {
            throw new UserIsNullException("Тело пользователя является пустым");
        }
        if (userRepository.getById(dto.id()) != null) {
            throw new UserExistsException("Пользователь существует в памяти");
        }
        if (dto.email() == null) {
            throw new UserNoEmailException("У пользователя нет почты");
        }
        if (dto.name().isBlank()) {
            throw new UserNoNameException("У пользователя нет имени");
        }
        User user = new User();
        return userRepository.save(user);
    }

    @Override
    public UserDto getById(Integer id) {
        if (id == null) {
            throw new InvalidUserIdException("Указан неверный ID пользователя");
        }
        User user = userRepository.getById(id);
        UserDto dto = mapper.mapToDto(user);
        return dto;
    }

    @Override
    public List<UserDto> getAll() {
        return userRepository.getAll()
                .stream()
                .map(UserMapper::mapToDto)
                .toList();
    }

    @Override
    public UserDto update(UserDto request) {
        if (userRepository.getById(request.id()) == null) {
            throw new UserNotFoundException("Пользователь не найден");
        }
        return userRepository.update(request);
    }

    @Override
    public void delete(UserDto user) {
        if (user == null) {
            throw new UserNotFoundException("Пользователь не найден");
        }
        if (userRepository.getById(user.getId()) == null) {
            throw new UserNotFoundException("Пользователь не найден");
        }
        userRepository.delete(user);
    }

    @Component
    @RequiredArgsConstructor
    public static class UserMapper {
        public static UserDto mapToDto(User user) {
            return new UserDto(
                    user.getId(),
                    user.getName(),
                    user.getEmail()
            );
        };
        public static User mapToEntity(UserDto dto) {
            return new User(
                    dto.id(),
                    dto.name(),
                    dto.email()
            );
        };
    }
}

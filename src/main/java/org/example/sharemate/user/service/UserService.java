package org.example.sharemate.user.service;

import org.example.sharemate.user.User;
import org.example.sharemate.user.UserCreateRequest;
import org.example.sharemate.user.UserUpdateRequest;
import org.example.sharemate.user.api.UserDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {
    UserDto create(UserCreateRequest request);
    UserDto getDtoById(Integer id);
    User getEntityById(Integer id);
    List<UserDto> getAll();
    UserDto update(Integer id, UserUpdateRequest request);
    void delete(Integer id);
}

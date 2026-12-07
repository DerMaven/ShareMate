package org.example.sharemate.user.service;

import org.example.sharemate.user.User;
import org.example.sharemate.user.UserUpdateRequest;
import org.example.sharemate.user.api.UserDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {
    public UserDto create(User user);
    public UserDto getById(Integer id);
    public List<UserDto> getAll(Integer limit, String sortField);
    public UserDto update(UserUpdateRequest request);
    public void delete(UserDto user);
}

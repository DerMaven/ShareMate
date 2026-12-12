package org.example.sharemate.user.api;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.sharemate.user.UserUpdateRequest;
import org.example.sharemate.user.UserCreateRequest;
import org.example.sharemate.user.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping
    public UserDto create(@RequestBody UserCreateRequest request, HttpServletRequest servletRequest) {
        log.info("Выполнен запрос по эндпоинту: '{} {}', Строка параметров запроса: '{}'", servletRequest.getMethod(), servletRequest.getRequestURI(), servletRequest.getQueryString());
        return userService.create(request);
    }

    @GetMapping("/{id}")
    public UserDto getById(@PathVariable Integer id, HttpServletRequest servletRequest) {
        log.info("Выполнен запрос по эндпоинту: '{} {}', Строка параметров запроса: '{}'", servletRequest.getMethod(), servletRequest.getRequestURI(), servletRequest.getQueryString());
        return userService.getDtoById(id);
    }

    @GetMapping
    public List<UserDto> getAll(HttpServletRequest servletRequest) {
        log.info("Выполнен запрос по эндпоинту: '{} {}', Строка параметров запроса: '{}'", servletRequest.getMethod(), servletRequest.getRequestURI(), servletRequest.getQueryString());
        return userService.getAll();
    }

    @PatchMapping("/{id}")
    public UserDto update(@PathVariable Integer id, @RequestBody UserUpdateRequest request, HttpServletRequest servletRequest) {
        log.info("Выполнен запрос по эндпоинту: '{} {}', Строка параметров запроса: '{}'", servletRequest.getMethod(), servletRequest.getRequestURI(), servletRequest.getQueryString());
        return userService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id, HttpServletRequest servletRequest) {
        log.info("Выполнен запрос по эндпоинту: '{} {}', Строка параметров запроса: '{}'", servletRequest.getMethod(), servletRequest.getRequestURI(), servletRequest.getQueryString());
        userService.delete(id);
    }
}

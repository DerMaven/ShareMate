package org.example.sharemate.item.api;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.sharemate.item.ItemCreateRequest;
import org.example.sharemate.item.ItemUpdateRequest;
import org.example.sharemate.item.service.ItemService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/items")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;

    @PostMapping
    public ItemDto create(@RequestHeader(value = "X-Sharer-User-Id") Integer sharerId, @RequestBody ItemCreateRequest request, HttpServletRequest servletRequest) {
        log.info("Выполнен запрос по эндпоинту: '{} {}', Строка параметров запроса: '{}'", servletRequest.getMethod(), servletRequest.getRequestURI(), servletRequest.getQueryString());
        return itemService.create(sharerId, request);
    }

    @GetMapping("/{id}")
    public ItemDto getById(@PathVariable Integer id, HttpServletRequest servletRequest) {
        log.info("Выполнен запрос по эндпоинту: '{} {}', Строка параметров запроса: '{}'", servletRequest.getMethod(), servletRequest.getRequestURI(), servletRequest.getQueryString());
        return itemService.getDtoById(id);
    }

    @GetMapping
    public List<ItemDto> getAll(@RequestHeader(value = "X-Sharer-User-Id") Integer sharerId, HttpServletRequest servletRequest) {
        log.info("Выполнен запрос по эндпоинту: '{} {}', Строка параметров запроса: '{}'", servletRequest.getMethod(), servletRequest.getRequestURI(), servletRequest.getQueryString());
        return itemService.getAll(sharerId);
    }

    @GetMapping("/search")
    public List<ItemDto> search(@RequestParam String text, HttpServletRequest servletRequest) {
        log.info("Выполнен запрос по эндпоинту: '{} {}', Строка параметров запроса: '{}'", servletRequest.getMethod(), servletRequest.getRequestURI(), servletRequest.getQueryString());
        return itemService.search(text);
    }

    @PatchMapping("/{id}")
    public ItemDto update(@RequestHeader(value = "X-Sharer-User-Id") Integer sharerId, @PathVariable Integer id, @RequestBody ItemUpdateRequest request, HttpServletRequest servletRequest) {
        log.info("Выполнен запрос по эндпоинту: '{} {}', Строка параметров запроса: '{}'", servletRequest.getMethod(), servletRequest.getRequestURI(), servletRequest.getQueryString());
        return itemService.update(sharerId, id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id, HttpServletRequest servletRequest) {
        log.info("Выполнен запрос по эндпоинту: '{} {}', Строка параметров запроса: '{}'", servletRequest.getMethod(), servletRequest.getRequestURI(), servletRequest.getQueryString());
        itemService.delete(id);
    }
}
package org.example.sharemate.item.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.sharemate.item.Item;
import org.example.sharemate.item.ItemCreateRequest;
import org.example.sharemate.item.ItemUpdateRequest;
import org.example.sharemate.item.api.ItemDto;
import org.example.sharemate.item.exception.*;
import org.example.sharemate.item.storage.ItemRepository;
import org.example.sharemate.user.User;
import org.example.sharemate.user.exception.InvalidUserIdException;
import org.example.sharemate.user.service.UserService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {
    private final UserService userService;
    @Qualifier("itemInMemoryRepository")
    private final ItemRepository itemRepository;

    @Override
    public ItemDto create(Integer sharerId, ItemCreateRequest request) {
        if (request == null) {
            throw new ItemRequestIsNullException("Тело запроса на создание вещи пустое.");
        }
        if (request.name() == null || request.name().isBlank()) {
            throw new ItemNoNameException("У вещи отсутствует имя");
        }
        if (request.description() == null) {
            throw new ItemNoDescriptionException("У вещи отсутствует описание");
        }
        if (request.available() == null) {
            throw new ItemIsNotAvailableException("Вещь не доступна");
        }
        if (sharerId == null) {
            throw new ItemHasNoSharerException("У вещи нету владельца");
        }

        User user = userService.getEntityById(sharerId);
        Item item = new Item();
        item.setName(request.name());
        item.setDescription(request.description());
        item.setAvailable(true);
        item.setOwner(user);
        return mapToDto(itemRepository.save(item));
    }

    @Override
    public ItemDto getDtoById(Integer id) {
        if (id == null) {
            throw new InvalidItemIdException("Указан неверный ID вещи");
        }
        Item item = itemRepository.getById(id);
        return mapToDto(item);
    }

    @Override
    public Item getEntityById(Integer id) {
        if (id == null) {
            throw new InvalidItemIdException("Указан неверный ID вещи");
        }
        return itemRepository.getById(id);
    }

    @Override
    public List<ItemDto> search(String text) {
        if (text == null || text.isBlank()) {
            return List.of();
        }
        log.info("Текст: {}", text);
        log.info("Все вещи: {}", itemRepository.getAll());
        List<ItemDto> items  = itemRepository.getAll()
                .stream()
                .filter(i ->
                        i.getAvailable() == true &&
                                (i.getName().toLowerCase().contains(text.toLowerCase()) ||
                                i.getDescription().toLowerCase().contains(text.toLowerCase())))
                .sorted(Comparator.comparing(Item::getName))
                .map(this::mapToDto)
                .toList();
        log.info("Результаты поиска: {}", items);
        return items;
    }

    @Override
    public List<ItemDto> getAll(Integer sharerId) {
        List<Item> allList = itemRepository.getAll();
        return allList.stream()
                .filter(i -> Objects.equals(i.getOwner().getId(), sharerId))
                .map(this::mapToDto)
                .sorted()
                .toList();
    }

    @Override
    public ItemDto update(Integer sharerId, Integer id, ItemUpdateRequest request) {
        if (sharerId == null) {
            throw new InvalidUserIdException("Не указан ID пользователя");
        }
        if (id == null) {
            throw new InvalidItemIdException("Не указан ID вещи");
        }
        Item item = itemRepository.update(sharerId, id, request);
        return mapToDto(item);
    }

    @Override
    public void delete(Integer id) {

    }

    private ItemDto mapToDto(Item item) {
        return new ItemDto(
                item.getId(),
                item.getName(),
                item.getDescription(),
                item.getAvailable()
        );
    }
}

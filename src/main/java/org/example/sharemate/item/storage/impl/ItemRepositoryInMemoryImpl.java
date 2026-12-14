package org.example.sharemate.item.storage.impl;

import lombok.RequiredArgsConstructor;
import org.example.sharemate.item.Item;
import org.example.sharemate.item.ItemUpdateRequest;
import org.example.sharemate.item.exception.InvalidItemSharerIdException;
import org.example.sharemate.item.exception.ItemIdIsNotEqualToRequestIdException;
import org.example.sharemate.item.exception.ItemNoNameException;
import org.example.sharemate.item.exception.SearchQueryIsEmptyException;
import org.example.sharemate.item.storage.ItemRepository;
import org.example.sharemate.user.storage.UserRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Objects;

@Primary
@Repository("itemInMemoryRepository")
@RequiredArgsConstructor
public class ItemRepositoryInMemoryImpl implements ItemRepository {
    private final HashMap<Integer, Item> items = new HashMap<>();
    private static Integer idCounter = 0;

    @Override
    public Item save(Item item) {
        Integer id = generateId();
        items.put(id, item);
        item.setId(id);
        return item;
    }

    @Override
    public Item getById(Integer id) {
        return items.get(id);
    }

    @Override
    public List<Item> getAll() {
        return items.values().stream().toList();
    }

    @Override
    public Item update(Integer sharerId, Integer id, ItemUpdateRequest request) {
        Item item = getById(id);
        if (!item.getOwner().getId().equals(sharerId)) {
            throw new InvalidItemSharerIdException(String.format("Эта вещь не принадлежит пользователю с ID: %s", sharerId));
        }
        if (request.id().isPresent()) {
            if (!Objects.equals(item.getId(), request.id().get())) {
                throw new ItemIdIsNotEqualToRequestIdException(String.format("ID в запросе (%s) не соответствует ID в параметрах (%s)", request.id().get(), id));
            }
            item.setId(request.id().get());
        }
        if (request.name().isPresent()) {
            if (request.name().get().isBlank()) {
                throw new ItemNoNameException("Не указано имя вещи для обновления!");
            }
            item.setName(request.name().get());
        }
        if (request.description().isPresent()) {
            item.setDescription(request.description().get());
        }
        if (request.available().isPresent()) {
            item.setAvailable(request.available().get());
        }
        items.put(item.getId(), item);
        return items.get(id);
    }

    private Integer generateId() {
        return ++idCounter;
    }
}

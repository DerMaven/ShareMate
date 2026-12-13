package org.example.sharemate.item.storage.impl;

import lombok.RequiredArgsConstructor;
import org.example.sharemate.item.Item;
import org.example.sharemate.item.ItemUpdateRequest;
import org.example.sharemate.item.storage.ItemRepository;
import org.example.sharemate.user.storage.UserRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;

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
        return null;
    }

    @Override
    public void delete(Item item) {

    }

    private Integer generateId() {
        return ++idCounter;
    }
}

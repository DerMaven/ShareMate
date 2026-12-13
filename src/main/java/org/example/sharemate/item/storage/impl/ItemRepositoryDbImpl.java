package org.example.sharemate.item.storage.impl;

import lombok.RequiredArgsConstructor;
import org.example.sharemate.item.Item;
import org.example.sharemate.item.ItemUpdateRequest;
import org.example.sharemate.item.storage.ItemRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository("itemDbRepository")
@RequiredArgsConstructor
public class ItemRepositoryDbImpl implements ItemRepository {
    @Override
    public Item save(Item item) {
        return null;
    }

    @Override
    public Item getById(Integer id) {
        return null;
    }

    @Override
    public List<Item> getAll() {
        return List.of();
    }

    @Override
    public Item update(Integer sharerId, Integer id, ItemUpdateRequest request) {
        return null;
    }

    @Override
    public void delete(Item item) {

    }
}

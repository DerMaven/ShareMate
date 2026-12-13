package org.example.sharemate.item.storage;

import org.example.sharemate.item.Item;
import org.example.sharemate.item.ItemUpdateRequest;

import java.util.List;

public interface ItemRepository {
    Item save(Item item);
    Item getById(Integer id);
    List<Item> getAll();
    Item update(Integer sharerId, Integer id, ItemUpdateRequest request);
    void delete(Item item);
}

package org.example.sharemate.item.service;

import org.example.sharemate.item.Item;
import org.example.sharemate.item.ItemCreateRequest;
import org.example.sharemate.item.ItemUpdateRequest;
import org.example.sharemate.item.api.ItemDto;

import java.util.List;

public interface ItemService {
    ItemDto create(Integer sharerId, ItemCreateRequest request);
    ItemDto getDtoById(Integer id);
    Item getEntityById(Integer id);
    List<ItemDto> search(String text);
    List<ItemDto> getAll(Integer sharerId);
    ItemDto update(Integer sharer, Integer id, ItemUpdateRequest request);
    void delete(Integer id);
}

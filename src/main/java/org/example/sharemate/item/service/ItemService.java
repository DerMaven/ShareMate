package org.example.sharemate.item.service;

import org.example.sharemate.item.ItemCreateRequest;
import org.example.sharemate.item.ItemUpdateRequest;
import org.example.sharemate.item.api.ItemDto;

import java.util.List;

public interface ItemService {
    ItemDto create(Integer sharerId, ItemCreateRequest request);
    ItemDto getById(Integer id);
    List<ItemDto> getAll();
    ItemDto update(Integer id, ItemUpdateRequest request);
    void delete(Integer id);
}

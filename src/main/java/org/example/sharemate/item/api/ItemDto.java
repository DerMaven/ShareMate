package org.example.sharemate.item.api;

public record ItemDto(
        Integer id,
        String name,
        String description,
        Boolean available
) {
}

package org.example.sharemate.item;

public record ItemUpdateRequest(
        Integer id,
        String name,
        String description,
        Boolean available
) {
}

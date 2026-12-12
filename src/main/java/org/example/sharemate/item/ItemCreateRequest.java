package org.example.sharemate.item;

public record ItemCreateRequest(
        String name,
        String description,
        Boolean available
) {
}

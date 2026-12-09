package org.example.sharemate.user.api;

import lombok.Builder;

@Builder
public record UserDto(
        Integer id,
        String name,
        String email
) {
}

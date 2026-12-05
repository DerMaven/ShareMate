package org.example.sharemate.user;

public record UpdateUserRequest(
        Integer id,
        String email,
        String username
) {
}

package org.example.sharemate.user;

public record UserUpdateRequest(
        String name,
        String email
) {
}

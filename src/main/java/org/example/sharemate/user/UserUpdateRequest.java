package org.example.sharemate.user;

import java.util.Optional;

public record UserUpdateRequest(
        Optional<String> name,
        Optional<String> email
) {
}

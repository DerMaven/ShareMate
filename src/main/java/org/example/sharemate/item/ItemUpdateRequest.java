package org.example.sharemate.item;

import java.util.Optional;

public record ItemUpdateRequest(
        Optional<Integer> id,
        Optional<String> name,
        Optional<String> description,
        Optional<Boolean> available
) {
}

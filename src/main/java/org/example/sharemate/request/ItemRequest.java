package org.example.sharemate.request;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.example.sharemate.item.Item;
import org.example.sharemate.user.User;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Data
@RequiredArgsConstructor
@Component
public class ItemRequest {
    private Integer id;
    private User user;
    private Item item;
    private LocalDateTime requestedAt;
}

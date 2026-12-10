package org.example.sharemate.item;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.example.sharemate.user.User;
import org.springframework.stereotype.Component;

@Data
@RequiredArgsConstructor
@Component
public class Item {
    private Integer id;
    private String name;
    private String description;
    private Boolean available;
    private User owner;
}

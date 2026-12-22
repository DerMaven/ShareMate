package org.example.sharemate.item;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.sharemate.user.User;
import org.springframework.stereotype.Component;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Component
public class Item {
    private Integer id;
    private String name;
    private String description;
    private Boolean available;
    private User owner;
}

package org.example.sharemate.item;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.example.sharemate.user.User;
import org.springframework.stereotype.Component;

import java.util.List;

@Data
@RequiredArgsConstructor
@Component
public class Item {
    private Integer id;
    private String name;
    private String description;
    private Integer pricePerDay;
    private Integer quantity = 1;
    private ItemQuality quality;
    private ItemStatus status;
    private List<String> photos;
    private User owner;
}

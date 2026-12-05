package org.example.sharemate.booking;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.example.sharemate.item.Item;
import org.example.sharemate.user.User;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Data
@RequiredArgsConstructor
@Component
public class Booking {
    private Integer id;
    private User renter;
    private Item item;
    private Integer totalPrice;
    private LocalDateTime start;
    private LocalDateTime end;
}

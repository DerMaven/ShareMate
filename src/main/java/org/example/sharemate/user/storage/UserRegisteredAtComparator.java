package org.example.sharemate.user.storage;

import org.example.sharemate.user.User;
import org.springframework.stereotype.Component;

import java.util.Comparator;

@Component
public class UserRegisteredAtComparator implements Comparator<User> {
    @Override
    public int compare(User user1, User user2) {
        return user1.getRegisteredAt().compareTo(user2.getRegisteredAt());
    }
}

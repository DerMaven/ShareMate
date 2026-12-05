package org.example.sharemate.user;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Data
@RequiredArgsConstructor
@Component
public class User {
    private Integer id;
    private String username;
    private String bio;
    private String email;
    private String password;
    private LocalDate registeredAt;
}

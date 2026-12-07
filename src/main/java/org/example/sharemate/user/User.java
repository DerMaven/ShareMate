package org.example.sharemate.user;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Data
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
@Component
public class User {
    private Integer id;
    private String name;
    private String email;
}

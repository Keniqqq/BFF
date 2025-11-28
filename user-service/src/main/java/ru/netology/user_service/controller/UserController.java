package ru.netology.user_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.user_service.model.User;

import java.util.Map;
@RestController
public class UserController {
    private static final Map<Long, User> USERS = Map.of(
            1L, new User(1L, "Иван Иванов", "Москва, ул. Ленина, д. 1", "+79001234567", "ivan@example.com"),
            2L, new User(2L, "Мария Петрова", "СПб, ул. Невский, д. 2", "+79007654321", "maria@example.com")
    );

    @GetMapping("/api/users/{userId}")
    public User getUser(@PathVariable Long userId) {
        return USERS.get(userId);
    }
}

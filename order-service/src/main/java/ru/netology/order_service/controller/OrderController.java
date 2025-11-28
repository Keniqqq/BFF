package ru.netology.order_service.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.order_service.model.Order;

import java.util.List;
import java.util.Map;

@RestController
public class OrderController {
    private static final Map<String, List<Order>> ORDERS = Map.of(
            "1", List.of(
                    new Order(101L, 1L, 5000.0, "RUB", List.of("Книга", "Ручка")),
                    new Order(102L, 1L, 12000.0, "RUB", List.of("Ноутбук", "Мышь"))
            ),
            "2", List.of(
                    new Order(201L, 2L, 3000.0, "RUB", List.of("Телефон", "Чехол"))
            )
    );

    @GetMapping("/api/orders/by-user/{user}")
    public List<Order> getOrdersByUser(@PathVariable String user) {
        return ORDERS.get(user);
    }
}

package ru.netology.bff_service.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import ru.netology.bff_service.Order;
import ru.netology.bff_service.User;
import ru.netology.bff_service.model.UserProfile;

import java.util.Collections;
import java.util.List;

@RestController
public class BffController {

    private final WebClient userClient = WebClient.builder()
            .baseUrl("http://localhost:8081")
            .build();

    private final WebClient orderClient = WebClient.builder()
            .baseUrl("http://localhost:8082")
            .build();

    @GetMapping("/api/site-bff/user/{userId}")
    public Mono<UserProfile> getUserProfile(@PathVariable Long userId) {
        Mono<User> userMono = userClient.get()
                .uri("/api/users/{userId}", userId)
                .retrieve()
                .bodyToMono(User.class);

        Mono<List<Order>> ordersMono = orderClient.get()
                .uri("/api/orders/by-user/{user}", userId.toString())
                .retrieve()
                .bodyToFlux(Order.class)
                .collectList();

        return userMono.zipWith(ordersMono)
                .map(tuple -> {
                    User user = tuple.getT1();
                    List<Order> orders = tuple.getT2() != null ? tuple.getT2() : Collections.emptyList();
                    return new UserProfile(user, orders);
                });
    }
}

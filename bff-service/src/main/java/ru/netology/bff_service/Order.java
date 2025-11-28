package ru.netology.bff_service;

import java.util.List;

public class Order {
    private Long id;
    private Long userId;
    private Double totalAmount;
    private String currency;
    private List<String> items;

    // constructors, getters, setters
    public Order(Long id, Long userId, Double totalAmount, String currency, List<String> items) {
        this.id = id;
        this.userId = userId;
        this.totalAmount = totalAmount;
        this.currency = currency;
        this.items = items;
    }
}

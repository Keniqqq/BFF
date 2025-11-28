package ru.netology.user_service.model;

public class User {
    private Long id;
    private String userId;
    private String totalAmount;
    private String currency;
    private String items;

    public User(Long id, String userId, String totalAmount, String currency, String items) {
        this.id = id;
        this.userId = userId;
        this.totalAmount = totalAmount;
        this.currency = currency;
        this.items = items;
    }
}

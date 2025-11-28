package ru.netology.bff_service.model;
import ru.netology.bff_service.User;
import ru.netology.bff_service.Order;
import java.util.List;

public class UserProfile {
    private Long id;
    private String fullName;
    private String deliveryAddress;
    private String phoneNumber;
    private String email;
    private List<Order> orders;

    public UserProfile(User user, List<Order> orders) {
        this.id = user.getId();
        this.fullName = user.getFullName();
        this.deliveryAddress = user.getDeliveryAddress();
        this.phoneNumber = user.getPhoneNumber();
        this.email = user.getEmail();
        this.orders = orders;
    }
}

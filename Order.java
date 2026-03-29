package com.gqt.model;

import jakarta.persistence.*;
import java.util.*;

@Entity
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userName;
    private double totalAmount;

    @ElementCollection
    private List<String> items;

    public Order() {}

    public Order(Long id, String userName, double totalAmount, List<String> items) {
        this.id = id;
        this.userName = userName;
        this.totalAmount = totalAmount;
        this.items = items;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }

    public List<String> getItems() { return items; }
    public void setItems(List<String> items) { this.items = items; }
}
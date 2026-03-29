package com.gqt.model;

import jakarta.persistence.*;

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private double price;
    private String feature1;
    private String feature2;
    private String rating;

    public Product() {}

    public Product(Long id, String name, String description, double price,
                   String feature1, String feature2, String rating) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.feature1 = feature1;
        this.feature2 = feature2;
        this.rating = rating;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getFeature1() { return feature1; }
    public void setFeature1(String feature1) { this.feature1 = feature1; }

    public String getFeature2() { return feature2; }
    public void setFeature2(String feature2) { this.feature2 = feature2; }

    public String getRating() { return rating; }
    public void setRating(String rating) { this.rating = rating; }
}
package com.gqt;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import com.gqt.model.Product;
import com.gqt.repository.ProductRepository;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private ProductRepository repo;

    @Override
    public void run(String... args) {

        repo.save(new Product(null, "iPhone 15", "Apple flagship", 79999, "A16", "48MP", "4.8"));
        repo.save(new Product(null, "OnePlus 12", "Android phone", 65999, "Snapdragon", "120Hz", "4.6"));
    }
}
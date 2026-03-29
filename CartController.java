package com.gqt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import java.util.*;
import com.gqt.model.*;

@RestController
@RequestMapping("/cart")
public class CartController {

    private List<CartItem> cart = new ArrayList<>();
    public List<CartItem> getCart() {
        return cart;
    }

    @Autowired
    private com.gqt.repository.ProductRepository productRepo;

    @PostMapping("/add")
    public String addToCart(@RequestBody CartItem item, HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "Please login first";
        }

        cart.add(item);
        return "Added to cart for user: " + user.getName();
    }

    @GetMapping
    public List<Map<String, Object>> viewCart() {

        List<Map<String, Object>> result = new ArrayList<>();

        for (CartItem item : cart) {
            Product p = productRepo.findById(item.getProductId()).orElse(null);

            Map<String, Object> map = new HashMap<>();
            map.put("name", p.getName());
            map.put("price", p.getPrice());
            map.put("quantity", item.getQuantity());

            result.add(map);
        }

        return result;
    }
}
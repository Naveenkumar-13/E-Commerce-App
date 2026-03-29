package com.gqt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import java.util.*;
import com.gqt.model.*;
import com.gqt.repository.*;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private ProductRepository productRepo;

    @Autowired
    private OrderRepository orderRepo;

    @Autowired
    private CartController cartController;

    @PostMapping("/checkout")
    public String checkout(@RequestParam String payment, HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null) return "❌ Please login first";

        // ✅ Validate payment
        if (!payment.equalsIgnoreCase("UPI") && !payment.equalsIgnoreCase("COD")) {
            return "❌ Invalid payment method";
        }

        List<CartItem> cart = cartController.getCart();

        if (cart.isEmpty()) return "❌ Cart is empty";

        double total = 0;
        List<String> items = new ArrayList<>();

        for (CartItem item : cart) {

            Optional<Product> optional = productRepo.findById(item.getProductId());

            if (optional.isEmpty()) continue; // skip invalid product

            Product p = optional.get();

            double sub = p.getPrice() * item.getQuantity();
            total += sub;

            items.add(p.getName() + " x" + item.getQuantity() + " = ₹" + sub);
        }

        Order order = new Order(null, user.getName(), total, items);

        orderRepo.save(order);

        cart.clear();

        return "🎉 Payment via " + payment + " successful! Order placed. Total: ₹" + total;
    }

    @GetMapping("/my")
    public List<Order> getMyOrders(HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            return new ArrayList<>();
        }
        System.out.println("User: " + user.getName());
        return orderRepo.findByUserName(user.getName());
    }

    @GetMapping
    public List<Order> getOrders() {
        return orderRepo.findAll();
    }
}
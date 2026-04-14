package com.example;

public class OrderService {
    public double calculateTotal(double price, int quantity, int age) {
        if (price < 0 || quantity < 0) {
            throw new IllegalArgumentException("Price and quantity must be positive");
        }
        double total = price * quantity;
        
        // Rules: Senior citizen (age > 60) gets 20% off. 
        // If not senior but total > 5000, 10% bulk discount.
        if (age > 60) return total * 0.80; 
        if (total > 5000) return total * 0.90; 
        
        return total;
    }
}
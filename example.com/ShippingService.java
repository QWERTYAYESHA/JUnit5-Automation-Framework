package com.example;

public class ShippingService {
    public double calculateShipping(double weight, String zone) {
        if (weight <= 0) {
            throw new IllegalArgumentException("Weight must be positive");
        }
        
        double baseRate;
        if (zone.equalsIgnoreCase("International")) {
            baseRate = 50.0;
        } else {
            baseRate = 10.0; // Local
        }
        
        // Extra $2 per kg
        return baseRate + (weight * 2);
    }
}
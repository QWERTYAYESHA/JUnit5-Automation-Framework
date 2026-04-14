package com.example;

public class InventoryService {
    private int stock = 100;

    public boolean dispenseItem(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        if (quantity > stock) {
            return false; // Not enough stock
        }
        stock -= quantity;
        return true;
    }

    public int getStockCount() {
        return stock;
    }
}
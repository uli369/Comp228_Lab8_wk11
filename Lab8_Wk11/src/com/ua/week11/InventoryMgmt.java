package com.ua.week11;

import java.util.HashMap;
import java.util.Map;

public class InventoryMgmt {
    private Map<String, Integer> inventory = new HashMap<>();

    public synchronized void addStock(String productId, int quantity) {
        int current = inventory.getOrDefault(productId, 0);
        inventory.put(productId, current + quantity);
    }

    public synchronized boolean removeStock(String productId, int quantity) {
        int current = inventory.getOrDefault(productId, 0);
        if (current < quantity) {
            return false;
        }
        inventory.put(productId, current - quantity);
        return true;
    }

    public synchronized int getStock(String productId) {
        return inventory.getOrDefault(productId, 0);
    }
}

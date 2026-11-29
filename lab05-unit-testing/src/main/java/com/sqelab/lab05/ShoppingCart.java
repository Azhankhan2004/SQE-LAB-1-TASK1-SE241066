package com.sqelab.lab05;

import java.util.LinkedHashMap;
import java.util.Map;

public class ShoppingCart {

    private final Map<String, Double> prices = new LinkedHashMap<>();
    private final Map<String, Integer> quantities = new LinkedHashMap<>();
    private int discountPercent = 0;

    public void addItem(String name, double price, int quantity) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Item name must not be empty");
        }
        if (price <= 0) {
            throw new IllegalArgumentException("Price must be more than 0");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be more than 0");
        }
        if (quantities.containsKey(name)) {
            quantities.put(name, quantities.get(name) + quantity);
        } else {
            prices.put(name, price);
            quantities.put(name, quantity);
        }
    }

    public boolean removeItem(String name) {
        if (!quantities.containsKey(name)) {
            return false;
        }
        quantities.remove(name);
        prices.remove(name);
        return true;
    }

    public void applyDiscount(int percent) {
        if (percent < 0 || percent > 50) {
            throw new IllegalArgumentException("Discount must be between 0 and 50");
        }
        discountPercent = percent;
    }

    public double getTotal() {
        double sum = 0;
        for (String name : quantities.keySet()) {
            sum = sum + prices.get(name) * quantities.get(name);
        }
        return sum * (100 - discountPercent) / 100.0;
    }

    public int getItemCount() {
        int count = 0;
        for (int quantity : quantities.values()) {
            count = count + quantity;
        }
        return count;
    }
}

package com.example.shop;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class ShoppingCart {
    private final Map<String, Product> catalog = new HashMap<>();
    private final Map<String, Integer> items = new HashMap<>();

    public void addProductToCatalog(Product product) {
        catalog.put(product.getId(), product);
    }

    public void addProduct(String productId, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Количество добавляемого товара должно быть положительным");
        }
        Product product = catalog.get(productId);
        if (product == null) {
            throw new IllegalArgumentException("Товар с ID '" + productId + "' не найден в каталоге");
        }
        int current = items.getOrDefault(productId, 0);
        if (current + quantity > product.getStock()) {
            throw new IllegalArgumentException("Недостаточно товара на складе");
        }
        items.put(productId, current + quantity);
    }

    public boolean removeProduct(String productId, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Количество для удаления должно быть положительным");
        }
        if (!items.containsKey(productId)) {
            throw new IllegalArgumentException("Товар отсутствует в корзине");
        }
        int current = items.get(productId);
        if (quantity > current) {
            throw new IllegalArgumentException("Нельзя удалить больше, чем есть в корзине");
        }
        if (quantity == current) {
            items.remove(productId);
            return true;
        }
        items.put(productId, current - quantity);
        return false;
    }

    public double calculateTotal(String promoCode) {
        double total = 0.0;
        for (Map.Entry<String, Integer> entry : items.entrySet()) {
            Product p = catalog.get(entry.getKey());
            total += p.getPrice() * entry.getValue();
        }
        if (promoCode != null) {
            double rate = switch (promoCode) {
                case "SALE10" -> 0.10;
                case "SALE20" -> 0.20;
                case "VIP30" -> 0.30;
                default -> throw new IllegalArgumentException("Неизвестный промокод: " + promoCode);
            };
            total = total * (1 - rate);
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public Map<String, Integer> getItems() {
        return Map.copyOf(items);
    }

    public Optional<Product> findInCatalog(String id) {
        return Optional.ofNullable(catalog.get(id));
    }
}
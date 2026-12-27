package com.example.shop;

public class Product {
    private final String id;
    private final String name;
    private final double price;
    private final int stock;

    public Product(String id, String name, double price, int stock) {
        if (price < 0) {
            throw new IllegalArgumentException("Цена товара не может быть отрицательной");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("Количество на складе не может быть отрицательным");
        }
        if (id == null || id.isBlank() || name == null || name.isBlank()) {
            throw new IllegalArgumentException("ID и название товара обязательны");
        }
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }

    @Override
    public String toString() {
        return "Product(id='" + id + "', name='" + name + "', price=" + price + ", stock=" + stock + ")";
    }
}
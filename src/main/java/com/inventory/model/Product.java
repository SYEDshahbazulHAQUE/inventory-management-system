package com.inventory.model;

public class Product {
    private int id;
    private String name;
    private String category;
    private double price;
    private int quantity;
    private int minimumStockLevel;

    public Product(int id, String name, String category, double price,
                   int quantity, int minimumStockLevel) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
        this.minimumStockLevel = minimumStockLevel;
    }
}

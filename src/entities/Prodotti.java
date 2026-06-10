package com.esercizio.catalog.entities;

public class Prodotti {
    private String name;
    private String category;
    private Double price;

    // COSTRUTTORE
    public Prodotti(String name, String category, Double price) {
        this.name = name;
        this.category = category;
        this.price = price;
    }

    // Metodi Get
    public String getName() {
        return name;
    }
    public String getCategory() {
        return category;
    }
    public Double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", price=" + price +
                '}';
    }
}
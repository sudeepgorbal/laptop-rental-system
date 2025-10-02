package com.lapease.rental.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Laptop {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name; 
    private String specs; 
    private String category; 
    private int dailyRentInRupees; 
    private String imageUrl;
    
    // NEW FIELD: Stock Management
    private int quantityInStock; 

    // 1. Default (no-arg) constructor (required by JPA)
    public Laptop() {}

    // 2. Parameterized constructor (Updated to include quantityInStock)
    public Laptop(String name, String specs, String category, int dailyRentInRupees, String imageUrl, int quantityInStock) {
        this.name = name;
        this.specs = specs;
        this.category = category;
        this.dailyRentInRupees = dailyRentInRupees;
        this.imageUrl = imageUrl;
        this.quantityInStock = quantityInStock;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSpecs() { return specs; }
    public void setSpecs(String specs) { this.specs = specs; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public int getDailyRentInRupees() { return dailyRentInRupees; }
    public void setDailyRentInRupees(int dailyRentInRupees) { this.dailyRentInRupees = dailyRentInRupees; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    
    // NEW GETTER AND SETTER for Stock
    public int getQuantityInStock() { return quantityInStock; }
    public void setQuantityInStock(int quantityInStock) { this.quantityInStock = quantityInStock; }
}
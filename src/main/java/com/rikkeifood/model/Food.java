package com.rikkeifood.model;

public class Food {
    private String name;
    private String category;
    private double price;
    private String imageFileName;

    public Food() {}

    public Food(String name, String category, double price, String imageFileName) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.imageFileName = imageFileName;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public String getImageFileName() { return imageFileName; }
    public void setImageFileName(String imageFileName) { this.imageFileName = imageFileName; }
}
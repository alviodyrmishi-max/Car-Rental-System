package com.example.carrentalsystem;

public class Car {
    private int id;
    private String brand;
    private String model;
    private int year;
    private int pricePerDay;
    private boolean available;
    private String image;

    public Car(int id, String brand, String model, int year, int pricePerDay, boolean available, String image) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.pricePerDay = pricePerDay;
        this.available = available;
        this.image = image;
    }

    public  int getId() {
        return id;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public int getPricePerDay() {
        return pricePerDay;
    }

    public boolean isAvailable() {
        return available;
    }

    public String getImage() {
        return image;
    }
}

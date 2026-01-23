package com.avizva.app2.dto;


import com.avizva.app2.dao.Watches;

public class WatcheDTO {

    private String name;
    private String brand;
    private String type;
    private double price;

    public WatcheDTO(Watches watch) {
        this.name = watch.getName();
        this.brand = watch.getBrand();
        this.type  = watch.getType();
        this.price = watch.getPrice();
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}

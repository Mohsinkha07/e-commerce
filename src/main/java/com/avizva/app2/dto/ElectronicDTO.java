package com.avizva.app2.dto;


import com.avizva.app2.dao.Electronics;

public class ElectronicDTO {

    private String name;

    private String type;

    private double price;

    public ElectronicDTO(Electronics electronic) {
        this.name = electronic.getName();
        this.type = electronic.getType();
        this.price = electronic.getPrice();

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

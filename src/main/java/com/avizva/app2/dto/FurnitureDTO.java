package com.avizva.app2.dto;


import com.avizva.app2.dao.Furniture;

public class FurnitureDTO {

    private String name;
    private String type;
    private Double price;
    private String material;

    public FurnitureDTO(Furniture furniture) {
        this.name = furniture.getName();
        this.type = furniture.getType();
        this.price = furniture.getPrice();
        this.material = furniture.getMaterial();
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}


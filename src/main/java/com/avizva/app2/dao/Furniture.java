package com.avizva.app2.dao;

import jakarta.persistence.*;



@Entity
@Table(name = "furniture")
public class Furniture {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;
    @Column(name = "name")
    private String name;
    @Column(name = "type")
    private String type;
    @Column(name = "price")
    private double price;
    @Column(name = "material")
    private String material;
    @Column(name ="description")
    private String description;

    public int getId() {
        return id;
    }

    public void setId(int fId) {
        this.id = fId;
    }

    public String getName() {return name;}

    public void setName(String name) {this.name = name;}

    public double getPrice() {
        return price;
    }

    public void setPrice(double fprice) {
        this.price = fprice;
    }

    public String getType() {
        return type;
    }

    public void setType(String fType) {
        this.type = fType;
    }

    public String getDescription() {return description;}

    public void setDescription(String description) {this.description = description;}

    public String getMaterial() {return material;}

    public void setMaterial(String material) {this.material = material;}

}

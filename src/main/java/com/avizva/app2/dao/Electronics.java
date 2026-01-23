package com.avizva.app2.dao;

import jakarta.persistence.*;

@Entity
@Table(name = "electronics")
public class Electronics {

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
    @Column(name = "description")
    private String description;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String eName) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double eprice) {
        this.price = price;
    }

    public String getType() {
        return type;
    }

    public void setType(String eType) {
        this.type = type;
    }

    public String getDescription() {return description;}

    public void setDescription(String description) {this.description = description;}

}

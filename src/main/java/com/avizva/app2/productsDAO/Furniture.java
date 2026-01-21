package com.avizva.app2.productsDAO;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Table(name = "furniture")
public class Furniture {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "furniture_id")
    private int fId;
    @Column(name = "furniture_id")
    private String fType;
    @Column(name = "furniture_id")
    private double fPrice;

    //material
    //desc


    public int getfId() {
        return fId;
    }

    public void setfId(int fId) {
        this.fId = fId;
    }

    public double getfPrice() {
        return fPrice;
    }

    public void setfPrice(double fprice) {
        this.fPrice = fprice;
    }

    public String getfType() {
        return fType;
    }

    public void setfType(String fType) {
        this.fType = fType;
    }
}

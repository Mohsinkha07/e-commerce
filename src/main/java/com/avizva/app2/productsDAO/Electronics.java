package com.avizva.app2.productsDAO;

import jakarta.persistence.*;
import lombok.*;


@Table(name = "electronics")
public class Electronics {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "electronic_id")
    private int eId;
    @Column(name = "electronic_name")
    private String eName;
    @Column(name = "electronic_type")
    private String eType;
    @Column(name = "electronic_price")
    private double Price;
// description
    public int geteId() {
        return eId;
    }

    public void seteId(int eId) {
        this.eId = eId;
    }

    public String geteName() {
        return eName;
    }

    public void seteName(String eName) {
        this.eName = eName;
    }

    public double getePrice() {
        return ePrice;
    }

    public void setePrice(double eprice) {
        this.ePrice = eprice;
    }

    public String geteType() {
        return eType;
    }

    public void seteType(String eType) {
        this.eType = eType;
    }
}

package com.avizva.app2.productsDAO;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Table(name = "watches")
public class Watches {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "watch_id")
    private int wId;
    @Column(name = "watch_name")
    private String wName;
    @Column(name = "watch_brand")
    private String wBrand;
    @Column(name = "watch_typr") //anolog smart digital
    private String wType;
    @Column(name = "watch_price")
    private double wPrice;
    //description
    public String getwBrand() {
        return wBrand;
    }

    public void setwBrand(String wBrand) {
        this.wBrand = wBrand;
    }

    public int getwId() {
        return wId;
    }

    public void setwId(int wId) {
        this.wId = wId;
    }

    public String getwName() {
        return wName;
    }

    public void setwName(String wName) {
        this.wName = wName;
    }

    public double getwPrice() {
        return wPrice;
    }

    public void setwPrice(double wprice) {
        this.wPrice = wprice;
    }

    public String getwType() {
        return wType;
    }

    public void setwType(String wType) {
        this.wType = wType;
    }
}

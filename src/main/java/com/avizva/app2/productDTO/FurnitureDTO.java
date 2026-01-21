package com.avizva.app2.productDTO;


import com.avizva.app.products.Furniture;

import lombok.Data;

@Data
public class FurnitureDTO {

    private String fType;

    private double fprice;

    public FurnitureDTO(Furniture fur) {
        this.fType = fur.getfType();
        this.fprice = fur.getfPrice();
    }
}

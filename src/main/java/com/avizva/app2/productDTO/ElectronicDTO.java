package com.avizva.app2.productDTO;

import com.avizva.app.products.Electronics;
import jakarta.persistence.Column;
import lombok.Data;

@Data
public class ElectronicDTO {

    private String eName;

    private String eType;

    private double eprice;

    public ElectronicDTO(Electronics electronics) {
        this.eName = electronics.geteName();
        this.eType = electronics.geteType();
        this.eprice = electronics.getePrice();

    }
}

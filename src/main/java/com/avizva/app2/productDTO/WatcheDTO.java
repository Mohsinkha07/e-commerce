package com.avizva.app2.productDTO;

import com.avizva.app.products.Watches;
import lombok.Data;

@Data
public class WatcheDTO {
    private String wName;

    private String wBrand;

    private String wType;

    private double wPrice;

    public WatcheDTO(Watches watch) {
        this.wName = watch.getwName();
        this.wBrand = watch.getwBrand();
        this.wType  = watch.getwType();
        this.wPrice = watch.getwPrice();
    }
}

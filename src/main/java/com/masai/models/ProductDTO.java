package com.masai.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ProductDTO {

    private String productName;     // ✅ FIXED
    private String manufacturer;    // ✅ FIXED
    private double price;           // ✅ use primitive
    private int quantity;           // ✅ use primitive

    // ⭐ IMPORTANT: Add this constructor manually
    public ProductDTO(String productName, String manufacturer, double price, int quantity) {
        this.productName = productName;
        this.manufacturer = manufacturer;
        this.price = price;
        this.quantity = quantity;
    }
}

package com.example.stock.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDto {

    private String name;
    private String category;
    private String company;
    private int quantity;
    private double price;
}
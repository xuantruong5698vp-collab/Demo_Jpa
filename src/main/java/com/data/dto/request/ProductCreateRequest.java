package com.data.dto.request;

import lombok.Data;

@Data
public class ProductCreateRequest {
    private int id;
    private String name;
    private String brand;
    private double price;
    private int stock;
}

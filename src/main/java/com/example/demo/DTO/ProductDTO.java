package com.example.demo.DTO;


import lombok.Builder;

@Builder
public class ProductDTO {
    Long id;
    String name;
    String description;
    Double price;
    Integer stock;
    Boolean active;
}

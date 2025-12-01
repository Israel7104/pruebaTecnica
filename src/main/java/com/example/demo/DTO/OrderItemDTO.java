package com.example.demo.DTO;

import com.example.demo.entity.Product;


public class OrderItemDTO {
    Long id;
    OrderDTO order;
    ProductDTO product;
    Integer quantity;
    Double unitPrice;
    Double lineTotal;


}

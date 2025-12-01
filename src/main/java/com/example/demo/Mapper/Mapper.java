package com.example.demo.Mapper;

import com.example.demo.DTO.OrderDTO;
import com.example.demo.DTO.ProductDTO;
import com.example.demo.DTO.UserDTO;
import com.example.demo.entity.Order;
import com.example.demo.entity.Product;
import com.example.demo.entity.User;

public class Mapper {


    /// Builder User to UserDTO
    public static UserDTO toDTO(User user) {
        if(user == null) return null;

        return UserDTO.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .password(user.getPassword())
                .build();
    }

    /// Builder Product to ProductDTO
    public static ProductDTO toDTO(Product product){
        if(product == null) return null;

        return ProductDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .stock(product.getStock())
                .active(product.getActive())
                .build();
    }

    /// Builder Order to OrderDTO
    public static OrderDTO toDTO(Order order){
        if (order == null) return null;

        return OrderDTO.builder()
                .id(order.getId())
                .customer(order.getCustomer())
                .createdAt(order.getCreatedAt())
                .status(order.getStatus())
                .total(order.getTotal())
                .build();
    }
}

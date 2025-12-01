package com.example.demo.Service;

import com.example.demo.DTO.OrderDTO;

import java.util.List;

public interface IOrderService {
    /// Add Order
    OrderDTO addOrder(OrderDTO orderDTO);


    /// See orders

    List<OrderDTO> showOrders();
}

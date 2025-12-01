package com.example.demo.Service;

import com.example.demo.DTO.OrderDTO;
import com.example.demo.Mapper.Mapper;
import com.example.demo.entity.Order;
import com.example.demo.repository.OrderRepository;
import jakarta.persistence.Entity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService implements IOrderService{

    @Autowired
    private OrderRepository repo;

    @Override
    public OrderDTO addOrder(OrderDTO orderDTO) {
        var order = Order.builder()
                .id(orderDTO.getId())
                .customer(orderDTO.getCustomer())
                .createdAt(orderDTO.getCreatedAt())
                .status(orderDTO.getStatus())
                .total(orderDTO.getTotal())
                .build();
        return Mapper.toDTO(repo.save(order));
    }

    @Override
    public List<OrderDTO> showOrders() {
        return repo.findAll().stream().map(Mapper::toDTO).toList();
    }
}

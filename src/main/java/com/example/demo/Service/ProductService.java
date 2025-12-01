package com.example.demo.Service;

import com.example.demo.DTO.ProductDTO;
import com.example.demo.Mapper.Mapper;
import com.example.demo.repository.ProductRepository;
import jakarta.persistence.Entity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService implements IProductService{


    @Autowired
    ProductRepository repo;

    @Override
    public List<ProductDTO> mostrarProductos() {
        return repo.findAll().stream().map(Mapper::toDTO).toList();
    }
}

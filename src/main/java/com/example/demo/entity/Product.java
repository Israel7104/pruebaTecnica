package com.example.demo.entity;

import jakarta.persistence.*;
import jakarta.websocket.Decoder;
import jakarta.websocket.Encoder;
import lombok.Getter;
import lombok.Setter;
import org.w3c.dom.Text;

@Entity
@Getter
@Setter
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
     @Column(columnDefinition = "MEDIUMTEXT")
    private String description;
    private Double price;
    private Integer stock;
    private Boolean active;

}

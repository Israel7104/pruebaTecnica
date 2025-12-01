package com.example.demo.DTO;


import com.example.demo.entity.Status;
import com.example.demo.entity.User;
import lombok.*;

import java.sql.Timestamp;


@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderDTO {
    Long id;
    User customer;
    Timestamp createdAt;
    Status status;
    Double total;
}

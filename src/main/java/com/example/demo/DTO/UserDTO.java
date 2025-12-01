package com.example.demo.DTO;


import com.example.demo.entity.Role;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter
@Builder
public class UserDTO {
    Long id;
    String username;
    String email;
    String password;
}

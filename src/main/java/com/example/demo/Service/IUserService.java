package com.example.demo.Service;

import com.example.demo.DTO.UserDTO;

import java.util.List;

public interface IUserService {
    /// Mirar usuario
    List<UserDTO> showUsers();


    ///Registrar usuario

    UserDTO userRegister(UserDTO userDto);



}

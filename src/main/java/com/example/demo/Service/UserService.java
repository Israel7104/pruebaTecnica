package com.example.demo.Service;

import com.example.demo.DTO.UserDTO;
import com.example.demo.Mapper.Mapper;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import jakarta.persistence.Entity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService implements IUserService{

    @Autowired
    private UserRepository repo;




    @Override
    public List<UserDTO> showUsers() {
        return repo.findAll().stream().map(Mapper::toDTO).toList() ;
    }

    @Override
    public UserDTO userRegister(UserDTO userDto) {
        var user = User.builder()
                .id(userDto.getId())
                .username(userDto.getUsername())
                .email(userDto.getEmail())
                .password(userDto.getPassword())
                .build();
        return Mapper.toDTO(repo.save(user));
    }


    /// Auth helpers

    public Boolean emailExists(String email){
        return repo.existsByEmail(email);
    }
}

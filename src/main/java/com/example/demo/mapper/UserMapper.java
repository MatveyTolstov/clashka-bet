package com.example.demo.mapper;

import org.springframework.stereotype.Component;

import com.example.demo.model.User;
import com.example.demo.modeldto.UserDTO;

@Component
public class UserMapper {
    public UserDTO toDTO(User user) {
        if (user == null) {
            return null;
        }
        return UserDTO.builder()
                .idUser(user.getIdUser())
                .login(user.getLogin())
                .number(user.getNumber())
                .passportSeries(user.getPassportSeries())
                .passportNumber(user.getPassportNumber())
                .balance(user.getBalance())
                .roleId(user.getRole() != null ? user.getRole().getIdRole() : null)
                .roleName(user.getRole() != null ? user.getRole().getRoleName() : null)
                .build();
    }

    public User toEntity(UserDTO userDTO) {
        if (userDTO == null) {
            return null;
        }
        return User.builder()
                .idUser(userDTO.getIdUser())
                .login(userDTO.getLogin())
                .number(userDTO.getNumber())
                .passportSeries(userDTO.getPassportSeries())
                .passportNumber(userDTO.getPassportNumber())
                .balance(userDTO.getBalance())
                .build();
    }
}



package com.example.demo.mapper;

import org.springframework.stereotype.Component;

import com.example.demo.model.Role;
import com.example.demo.modeldto.RoleDTO;

@Component
public class RoleMapper {
    public RoleDTO toDTO(Role role) {
        if (role == null) {
            return null;
        }
        return new RoleDTO(role.getIdRole(), role.getRoleName());
    }

    public Role toEntity(RoleDTO roleDTO) {
        if (roleDTO == null) {
            return null;
        }
        return Role.builder()
                .idRole(roleDTO.getIdRole())
                .roleName(roleDTO.getRoleName())
                .build();
    }
}



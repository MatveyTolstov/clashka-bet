package com.example.demo.service;

import com.example.demo.mapper.RoleMapper;
import com.example.demo.model.Role;
import com.example.demo.modeldto.RoleDTO;
import com.example.demo.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RoleService {
    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;

    public List<RoleDTO> getAllRoles() {
        return roleRepository.findAll().stream()
                .map(roleMapper::toDTO)
                .collect(Collectors.toList());
    }

    public Optional<RoleDTO> getRoleById(Long id) {
        return roleRepository.findById(id)
                .map(roleMapper::toDTO);
    }

    public Optional<RoleDTO> getRoleByName(String roleName) {
        return roleRepository.findByRoleName(roleName)
                .map(roleMapper::toDTO);
    }

    @Transactional
    public RoleDTO createRole(RoleDTO roleDTO) {
        Role role = Role.builder()
                .roleName(roleDTO.getRoleName())
                .build();
        Role savedRole = roleRepository.save(role);
        return roleMapper.toDTO(savedRole);
    }

    @Transactional
    public RoleDTO updateRole(Long id, RoleDTO roleDTO) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Роль не найдена"));
        role.setRoleName(roleDTO.getRoleName());
        Role savedRole = roleRepository.save(role);
        return roleMapper.toDTO(savedRole);
    }

    @Transactional
    public void deleteRole(Long id) {
        if (!roleRepository.existsById(id)) {
            throw new RuntimeException("Роль не найдена");
        }
        roleRepository.deleteById(id);
    }
}


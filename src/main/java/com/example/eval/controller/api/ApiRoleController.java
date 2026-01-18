package com.example.eval.controller.api;

import com.example.eval.dto.RoleDto;
import com.example.eval.model.Role;
import com.example.eval.service.RoleService;
import com.example.eval.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ApiRoleController {

    @Autowired
    private RoleService roleService;

    @GetMapping("/api/role/index")
    public List<RoleDto> getAllUsers() {
        List<Role> role = roleService.findAll();
        return role.stream().map(RoleDto::new).toList();
    }
}

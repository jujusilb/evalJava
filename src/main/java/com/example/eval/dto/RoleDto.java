package com.example.eval.dto;


import com.example.eval.model.Users;
import lombok.Value;
import com.example.eval.model.Role;

import java.io.Serializable;


@Value
public class RoleDto {
    long id;
    String name;

    public RoleDto(Role role) {
        this.id = role.getId();
        this.name = role.getName();
    }
}

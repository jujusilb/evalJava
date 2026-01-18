package com.example.eval.dto;

import lombok.Value;
import com.example.eval.model.Users;

import java.io.Serializable;

@Value
public class UsersDto implements Serializable {
    Long id;
    String email;

    public UsersDto(Users user) {
        this.id = user.getId();
        this.email = user.getEmail();
        //this.nom = user.getNom();
        //this.prenom = user.getPrenom();
    }
}
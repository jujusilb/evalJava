package com.example.eval.controller.api;

import com.example.eval.dto.UsersDto;
import com.example.eval.manager.JwtTokenManager;
import com.example.eval.model.Users;
import com.example.eval.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class ApiUsersController {

    @Autowired
    private UsersService usersService;

    @GetMapping("/api/users/index")
    public List<UsersDto> getAllUsers() {
        List<Users> users = usersService.findAll();
        return users.stream().map(UsersDto::new).toList();
    }





}

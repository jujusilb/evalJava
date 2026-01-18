package com.example.eval.controller.api;

import com.example.eval.manager.JwtTokenManager;
import com.example.eval.model.Users;
import com.example.eval.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;


@RestController
public class ApiAuthController {

    @Autowired
    private UsersService usersService;

    @Autowired
    JwtTokenManager jwtTokenManager;

    @PostMapping("/api/auth/login")
    public Map<String, String> login(
            @RequestBody Map<String, String> body) {
        Map<String, String> map = new HashMap<>();
        String token = jwtTokenManager.generateToken(body.get("email"));
        map.put("token", token);
        return map;
    }

    @PostMapping("/api/auth/register")
    public ResponseEntity<Users> register(@RequestBody Users user) {
        Users savedUser = usersService.register(user);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

}

package com.example.eval.controller.api;

import com.example.eval.dto.CategorieDto;
import com.example.eval.model.Categorie;
import com.example.eval.model.Users;
import com.example.eval.service.CategorieService;
import com.example.eval.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

public class ApiCategorieController {

    @Autowired
    private CategorieService categorieService;

    @GetMapping("/api/category/index")
    public List<CategorieDto> getAllUsers() {
        List<Categorie> categories = categorieService.index();
        return categories.stream().map(CategorieDto::new).toList();
    }
}

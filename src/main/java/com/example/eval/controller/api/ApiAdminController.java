package com.example.eval.controller.api;

import com.example.eval.dto.CommandeDto;
import com.example.eval.dto.UsersDto;
import com.example.eval.model.Categorie;
import com.example.eval.model.Commande;
import com.example.eval.model.Users;
import com.example.eval.service.CommandeService;
import com.example.eval.model.Product;
import com.example.eval.service.CategorieService;
import com.example.eval.service.ProductService;
import com.example.eval.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ApiAdminController{

    @Autowired
    private CommandeService commandeService;

    @Autowired
    private UsersService usersService ;
    @Autowired
    private CategorieService categorieService;

    @Autowired
    private ProductService productService;

    @GetMapping("/api/admin/users")
    public List<UsersDto> getAllUsers() {
        return usersService.getAllUsers().stream().map(UsersDto::new).toList();
    }

    @PutMapping("/api/admin/users/update/{id}")
    public UsersDto updateUser(@PathVariable Long id, @RequestBody Users userDetails) {
        Users updatedUser = usersService.modifie(id, userDetails);
        return new UsersDto(updatedUser);
    }

    @PostMapping("/api/admin/product/create")
    public Product createProduct(@RequestBody Product product) {
        return productService.enregistrer(product);
    }

    @PutMapping("/api/admin/product/modifie/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product product) {
        product.setId(id);
        return productService.enregistrer(product);
    }

    @DeleteMapping("/admin/product/delete/{id}")
    public void deleteProduct(@PathVariable Long id) {
        Product product = productService.affichage(id);
        if (product != null) {
            productService.supprimer(product);
        }
    }

    @PostMapping("/api/admin/categorie/create")
    public Categorie createCategorie(@RequestBody Categorie categorie) {
        return categorieService.enregistrer(categorie);
    }

    @PutMapping("/api/admin/categorie/update/{id}")
    public Categorie updateCategorie(@PathVariable Long id, @RequestBody Categorie categorie) {
        categorie.setId(id);
        return categorieService.enregistrer(categorie);
    }

    @DeleteMapping("/api/admin/categorie/delete/{id}")
    public void deleteCategorie(@PathVariable Categorie categorie) {
        categorieService.supprimer(categorie);
    }


    @GetMapping("/api/commande/index")
    public List<CommandeDto> getAllOrders() {
        List<Commande> commandes = commandeService.index();
        return commandes.stream().map(CommandeDto::new).toList();
    }
}

package com.example.eval.controller.api;

import com.example.eval.dto.ProductDto;
import com.example.eval.model.Product;
import com.example.eval.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Pageable;
import java.util.List;

@RestController
public class ApiProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/api/products")
    public Page<ProductDto> getAllProduct(Pageable pageable) {
        return productService.index(pageable).map(ProductDto::new);
    }

    @GetMapping("/api/products/{id}")
    public ProductDto detail(@PathVariable Long id) {
        Product product = productService.affichage(id);
        return new ProductDto(product);
    }

    @GetMapping("/api/product/search")
    public List<ProductDto> searchProduct(
        @RequestParam(required = false) String name,
        @RequestParam(required = false) String categorie) {
        List<Product> products = productService.recherche(name, categorie);
        return products.stream().map(ProductDto::new).toList();
    }
}

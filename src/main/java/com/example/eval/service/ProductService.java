package com.example.eval.service;

import com.example.eval.model.Product;
import com.example.eval.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public Page<Product> index(Pageable pageable) {
        return productRepository.findAll(pageable);
    }

    public Product enregistrer(Product product) {
        return productRepository.save(product);
    }

    public Product affichage(Long id) {
        return this.productRepository.findById(id).orElse(null);
    }

    public List<Product> recherche(String product, String categorie) {
        return this.productRepository.searchProducts(product, categorie);
    }

    public void supprimer(Product product) {
        this.productRepository.delete(product);
    }
}

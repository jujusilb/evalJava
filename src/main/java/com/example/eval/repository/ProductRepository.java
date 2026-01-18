package com.example.eval.repository;

import com.example.eval.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("SELECT p FROM Product p WHERE p.name LIKE %:nom% OR p.categorie.name LIKE %:cat%")
    List<Product> searchProducts(@Param("nom") String nom, @Param("cat") String cat);

}

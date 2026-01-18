package com.example.eval.model;

import jakarta.persistence.*;
import lombok.Data;
import com.example.eval.model.Users;
import com.example.eval.model.Product;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
public class Commande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Users user;

    private LocalDateTime orderDate;
    private Float totalAmount;
    private String status;

    @ManyToOne
   private Product product;

    private int quantite;
}

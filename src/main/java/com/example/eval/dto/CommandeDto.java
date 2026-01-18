package com.example.eval.dto;

import com.example.eval.model.Product;
import com.example.eval.model.Users;
import jakarta.persistence.ManyToOne;
import lombok.Value;
import com.example.eval.model.Commande;

import java.io.Serializable;
import java.time.LocalDateTime;


@Value
public class CommandeDto{
    private long id;
    private Long userId;
    private LocalDateTime orderDate;
    private Float totalAmount;
    private String status;
    private Long productId;
    private int quantite;

    public CommandeDto(Commande commande) {
        this.id = commande.getId();
        this.userId = (commande.getUser() != null) ? commande.getUser().getId() : null;
        this.orderDate = commande.getOrderDate();
        this.totalAmount = commande.getTotalAmount();
        this.status = commande.getStatus();
        this.productId = (commande.getProduct() != null) ? commande.getProduct().getId() : null;
        this.quantite = commande.getQuantite();
    }
}

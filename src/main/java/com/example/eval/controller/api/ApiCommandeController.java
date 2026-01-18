package com.example.eval.controller.api;

import com.example.eval.dto.CommandeDto;
import com.example.eval.model.Commande;
import com.example.eval.model.Users;
import com.example.eval.service.CommandeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
public class ApiCommandeController {
    @Autowired
    private CommandeService  commandeService;

    @PostMapping("/api/orders")
    public CommandeDto create(@RequestBody Commande commande) {
        Commande newCommande = commandeService.enregistrer(commande);
        return new CommandeDto(newCommande);
    }

    @GetMapping("/api/my-orders")
    public List<CommandeDto> getMyOrders(Authentication authentication) {
        if (authentication == null) {
            throw new RuntimeException("Vous devez être connecté (Token manquant ou invalide)");
        }
        Users currentUser = (Users) authentication.getPrincipal();
        List<Commande> mesCommandes = commandeService.fetch_my_orders(currentUser.getId());

        return mesCommandes.stream()
                .map(CommandeDto::new)
                .collect(Collectors.toList());
    }

}

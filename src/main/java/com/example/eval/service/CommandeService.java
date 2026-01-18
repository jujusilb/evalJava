package com.example.eval.service;

import com.example.eval.model.Categorie;
import com.example.eval.model.Commande;
import com.example.eval.repository.CommandeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommandeService {

    @Autowired
    private CommandeRepository commandeRepository;
    public List<Commande> index() {
        return this.commandeRepository.findAll();
    }

    public Commande enregistrer(Commande commande) {
        return commandeRepository.save(commande );
    }

    public List<Commande> fetch_my_orders(Long userId) {
        return commandeRepository.findByUserId(userId);
    }
}

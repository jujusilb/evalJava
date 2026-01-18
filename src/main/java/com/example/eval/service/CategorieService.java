package com.example.eval.service;

import com.example.eval.model.Categorie;
import com.example.eval.repository.CategorieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategorieService {


    @Autowired
    private CategorieRepository categorieRepository;


    public List<Categorie> index() {
        return this.categorieRepository.findAll();
    }

    public Categorie enregistrer(Categorie categorie) {
        return categorieRepository.save(categorie);
    }

    public Categorie affichage(Long id) {
        return this.categorieRepository.findById(id).orElse(null);
    }

    public void supprimer(Categorie categorie) {
        this.categorieRepository.delete(categorie);
    }
}

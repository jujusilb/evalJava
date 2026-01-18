package com.example.eval.dto;

import com.example.eval.model.Categorie;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Value;

import java.io.Serializable;

/**
 * DTO for {@link org.example.demosecurity.model.Category}
 */
@Data
@NoArgsConstructor
public class CategorieDto {
    long id;
    String name;



    public CategorieDto(Categorie categorie) {
        this.id = categorie.getId();
        this.name = categorie.getName();

    }

}

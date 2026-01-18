    package com.example.eval.dto;


    import com.example.eval.model.Categorie;
    import com.example.eval.model.Product;
    import lombok.Value;

    import java.time.LocalDateTime;


    @Value
    public class ProductDto{
        Long Id;
        String name;
        String description;
        Float price;
        Categorie categorie;
        int stockQuantity;
        LocalDateTime createdAt;
        String lienImage;

        public ProductDto(Product product) {
            this.Id = product.getId();
            this.name = product.getName();
            this.description = product.getDescription();
            this.price = product.getPrice();
            this.categorie = product.getCategorie();
            this.stockQuantity = product.getStockQuantity();
            this.createdAt = product.getCreatedAt();
            this.lienImage = product.getLienImage();
        }
    }


package fr.fms.SpringStockMvc.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;


@Entity
@Data @AllArgsConstructor @NoArgsConstructor @ToString
public class Article {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message="Le nom est obligatoire")
    @Size(min=1, max=100, message="Le nom doit contenir entre 1 et 100 caractères")
    private String name;

    private String brand;
    private double price;

    @ManyToOne
    private Category category;

    public Article(String name, String brand, double price, Category category) {
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.category = category;
    }
}

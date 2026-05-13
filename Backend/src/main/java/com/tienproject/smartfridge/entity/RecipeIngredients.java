package com.tienproject.smartfridge.entity;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Table
@Getter@Setter@NoArgsConstructor@AllArgsConstructor
public class RecipeIngredients {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "recipe_id")
    private Long recipe_id;
    @Column(name = "food_name", nullable = false)
    private String food_name;
}

package com.tienproject.smartfridge.entity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "recipes")
@Getter@Setter@NoArgsConstructor@AllArgsConstructor
public class Recipes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "recipe_id")
    private Long recipe_id;
    @Column(name = "food_name", nullable = false)
    private String title;
    @Column(columnDefinition = "TEXT")
    private String instructions;
}

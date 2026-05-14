package com.tienproject.smartfridge.entity;
import com.tienproject.smartfridge.entity.Enum.Difficulty;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "recipes")
@Getter@Setter@NoArgsConstructor@AllArgsConstructor
public class Recipes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "recipe_id")
    private Long recipeId;
    @Column(name = "title", nullable = false)
    private String title;
    @Column(columnDefinition = "TEXT")
    private String instructions;
    @Column(name = "cooking_time", nullable = false)
    private Integer cookingTime;
    @Column(name = "description", nullable = false)
    private String description;
    @Enumerated(EnumType.STRING)
    private Difficulty difficulty;
    @ManyToOne
    @JoinColumn(name="food_id")
    private Foods food;
}

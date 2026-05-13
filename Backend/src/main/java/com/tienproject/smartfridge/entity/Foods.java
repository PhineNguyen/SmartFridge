package com.tienproject.smartfridge.entity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table
@Getter @Setter @NoArgsConstructor @AllArgsConstructor

public class Foods {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "food_id")
    private Long foodId;

    @Column(name = "name", nullable = false)
    private String name;
    @Column(name = "Date_time", nullable = false)
    private LocalDate expiryDate;
    @Column(name = "quantity", nullable = false)
    private Integer quantity;
    @Column(name = "imageUrl", nullable = false)
    private String imageUrl;
}

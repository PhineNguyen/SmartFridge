package com.tienproject.smartfridge.entity;
import com.tienproject.smartfridge.entity.Enum.Unit;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name = "recipe_ingredients")
@Getter@Setter@NoArgsConstructor@AllArgsConstructor
public class RecipeIngredients {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //Kết nối với bảng công thức
    @ManyToOne
    @JoinColumn(name = "recipe_id", nullable = false)
    private Recipes recipe;

    //Kết nối với bản thực phẩm (để so khớp số lượng trong tủ lạnh)
    @ManyToOne
    @JoinColumn(name = "food_id", nullable = false)
    private Foods food;

    @Column(name = "quantity_required", nullable = false)
    private Double quantityRequired; //Số lượng cần cho món ăn
    @Enumerated(EnumType.STRING)
    @Column(name = "unit", nullable = false)
    private Unit unit; //Đơn vị tính: gram, cái, ml...

}

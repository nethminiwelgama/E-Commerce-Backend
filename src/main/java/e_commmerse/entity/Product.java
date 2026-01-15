package e_commmerse.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Product entity representing a product in the e-commerce platform
 */
@Entity
@Table(name = "products", indexes = {
    @Index(name = "idx_product_name", columnList = "productName"),
    @Index(name = "idx_category", columnList = "category"),
    @Index(name = "idx_active", columnList = "active")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product extends BaseEntity {
    
    @Column(nullable = false, unique = true, length = 100)
    private String productName;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    @Column(nullable = false)
    private Double price;
    
    @Column(nullable = false)
    private Integer stock;
    
    @Column(length = 100)
    private String category;
    
    @Column(nullable = false)
    private Boolean active = true;
}

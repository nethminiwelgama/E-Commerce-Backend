package e_commmerse.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Product Data Transfer Object
 * Used for API request/response
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {
    
    private Long id;
    private String productName;
    private String description;
    private Double price;
    private Integer stock;
    private String category;
    private Boolean active;
}

package e_commmerse.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

/**
 * Order Data Transfer Object
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDTO {
    
    private Long id;
    private Long userId;
    private Double totalAmount;
    private String status;
    private String shippingAddress;
    private String paymentMethod;
    private Boolean isPaid;
    private List<OrderItemDTO> orderItems;
}

package e_commmerse.service;

import e_commmerse.dto.OrderDTO;
import java.util.List;

/**
 * Service interface for Order operations
 */
public interface OrderService {
    
    OrderDTO createOrder(OrderDTO orderDTO);
    
    OrderDTO getOrderById(Long id);
    
    List<OrderDTO> getOrdersByUserId(Long userId);
    
    List<OrderDTO> getAllOrders();
    
    OrderDTO updateOrderStatus(Long id, String status);
    
    void deleteOrder(Long id);
}

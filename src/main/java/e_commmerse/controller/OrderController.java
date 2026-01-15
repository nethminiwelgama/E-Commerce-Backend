package e_commmerse.controller;

import e_commmerse.dto.OrderDTO;
import e_commmerse.dto.ResponseDTO;
import e_commmerse.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * REST Controller for Order endpoints
 */
@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*", maxAge = 3600)
public class OrderController {
    
    @Autowired
    private OrderService orderService;
    
    @PostMapping
    public ResponseEntity<ResponseDTO<OrderDTO>> createOrder(@RequestBody OrderDTO orderDTO) {
        OrderDTO createdOrder = orderService.createOrder(orderDTO);
        ResponseDTO<OrderDTO> response = new ResponseDTO<OrderDTO>(true, "Order created successfully", createdOrder);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ResponseDTO<OrderDTO>> getOrderById(@PathVariable Long id) {
        OrderDTO order = orderService.getOrderById(id);
        ResponseDTO<OrderDTO> response = new ResponseDTO<OrderDTO>(true, "Order retrieved successfully", order);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<ResponseDTO<List<OrderDTO>>> getOrdersByUserId(@PathVariable Long userId) {
        List<OrderDTO> orders = orderService.getOrdersByUserId(userId);
        ResponseDTO<List<OrderDTO>> response = new ResponseDTO<List<OrderDTO>>(true, "Orders retrieved successfully", orders);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    @GetMapping
    public ResponseEntity<ResponseDTO<List<OrderDTO>>> getAllOrders() {
        List<OrderDTO> orders = orderService.getAllOrders();
        ResponseDTO<List<OrderDTO>> response = new ResponseDTO<List<OrderDTO>>(true, "Orders retrieved successfully", orders);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    @PutMapping("/{id}/status")
    public ResponseEntity<ResponseDTO<OrderDTO>> updateOrderStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        OrderDTO updatedOrder = orderService.updateOrderStatus(id, status);
        ResponseDTO<OrderDTO> response = new ResponseDTO<OrderDTO>(true, "Order status updated successfully", updatedOrder);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseDTO<Void>> deleteOrder(@PathVariable Long id) {
        orderService.deleteOrder(id);
        ResponseDTO<Void> response = new ResponseDTO<Void>(true, "Order deleted successfully", null);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}

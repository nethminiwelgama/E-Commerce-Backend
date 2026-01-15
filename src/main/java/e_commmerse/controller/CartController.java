package e_commmerse.controller;

import e_commmerse.dto.CartDTO;
import e_commmerse.dto.ResponseDTO;
import e_commmerse.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * REST Controller for Cart endpoints
 */
@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "*", maxAge = 3600)
public class CartController {
    
    @Autowired
    private CartService cartService;
    
    @PostMapping
    public ResponseEntity<ResponseDTO<CartDTO>> addToCart(@RequestBody CartDTO cartDTO) {
        CartDTO addedItem = cartService.addToCart(cartDTO);
        ResponseDTO<CartDTO> response = new ResponseDTO<CartDTO>(true, "Item added to cart successfully", addedItem);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ResponseDTO<CartDTO>> getCartItem(@PathVariable Long id) {
        CartDTO cartItem = cartService.getCartItem(id);
        ResponseDTO<CartDTO> response = new ResponseDTO<CartDTO>(true, "Cart item retrieved successfully", cartItem);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<ResponseDTO<List<CartDTO>>> getCartByUserId(@PathVariable Long userId) {
        List<CartDTO> cartItems = cartService.getCartByUserId(userId);
        ResponseDTO<List<CartDTO>> response = new ResponseDTO<List<CartDTO>>(true, "Cart items retrieved successfully", cartItems);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ResponseDTO<CartDTO>> updateCartItem(
            @PathVariable Long id,
            @RequestBody CartDTO cartDTO) {
        CartDTO updatedItem = cartService.updateCartItem(id, cartDTO);
        ResponseDTO<CartDTO> response = new ResponseDTO<CartDTO>(true, "Cart item updated successfully", updatedItem);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseDTO<Void>> removeFromCart(@PathVariable Long id) {
        cartService.removeFromCart(id);
        ResponseDTO<Void> response = new ResponseDTO<Void>(true, "Item removed from cart successfully", null);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    @DeleteMapping("/clear/{userId}")
    public ResponseEntity<ResponseDTO<Void>> clearCart(@PathVariable Long userId) {
        cartService.clearCart(userId);
        ResponseDTO<Void> response = new ResponseDTO<Void>(true, "Cart cleared successfully", null);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}

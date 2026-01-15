package e_commmerse.service;

import e_commmerse.dto.CartDTO;
import java.util.List;

/**
 * Service interface for Cart operations
 */
public interface CartService {
    
    CartDTO addToCart(CartDTO cartDTO);
    
    CartDTO getCartItem(Long id);
    
    List<CartDTO> getCartByUserId(Long userId);
    
    CartDTO updateCartItem(Long id, CartDTO cartDTO);
    
    void removeFromCart(Long id);
    
    void clearCart(Long userId);
}

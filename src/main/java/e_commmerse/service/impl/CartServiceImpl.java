package e_commmerse.service.impl;

import e_commmerse.dto.CartDTO;
import e_commmerse.entity.Cart;
import e_commmerse.entity.Product;
import e_commmerse.entity.User;
import e_commmerse.repository.CartRepository;
import e_commmerse.repository.ProductRepository;
import e_commmerse.repository.UserRepository;
import e_commmerse.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service implementation for Cart operations
 */
@Service
public class CartServiceImpl implements CartService {
    
    @Autowired
    private CartRepository cartRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private ProductRepository productRepository;
    
    @Override
    public CartDTO addToCart(CartDTO cartDTO) {
        User user = userRepository.findById(cartDTO.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + cartDTO.getUserId()));
        
        Product product = productRepository.findById(cartDTO.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + cartDTO.getProductId()));
        
        Cart existingCart = cartRepository.findByUserIdAndProductId(cartDTO.getUserId(), cartDTO.getProductId());
        
        if (existingCart != null) {
            existingCart.setQuantity(existingCart.getQuantity() + cartDTO.getQuantity());
            cartRepository.save(existingCart);
            return convertToDTO(existingCart, product);
        }
        
        Cart cart = new Cart();
        cart.setUser(user);
        cart.setProduct(product);
        cart.setQuantity(cartDTO.getQuantity());
        
        Cart savedCart = cartRepository.save(cart);
        return convertToDTO(savedCart, product);
    }
    
    @Override
    public CartDTO getCartItem(Long id) {
        Cart cart = cartRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cart item not found with id: " + id));
        return convertToDTO(cart, cart.getProduct());
    }
    
    @Override
    public List<CartDTO> getCartByUserId(Long userId) {
        return cartRepository.findByUserId(userId).stream()
                .map(cart -> convertToDTO(cart, cart.getProduct()))
                .collect(Collectors.toList());
    }
    
    @Override
    public CartDTO updateCartItem(Long id, CartDTO cartDTO) {
        Cart cart = cartRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cart item not found with id: " + id));
        
        cart.setQuantity(cartDTO.getQuantity());
        Cart updatedCart = cartRepository.save(cart);
        return convertToDTO(updatedCart, updatedCart.getProduct());
    }
    
    @Override
    public void removeFromCart(Long id) {
        Cart cart = cartRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cart item not found with id: " + id));
        cartRepository.delete(cart);
    }
    
    @Override
    public void clearCart(Long userId) {
        List<Cart> cartItems = cartRepository.findByUserId(userId);
        cartRepository.deleteAll(cartItems);
    }
    
    private CartDTO convertToDTO(Cart cart, Product product) {
        return new CartDTO(
                cart.getId(),
                cart.getUser().getId(),
                cart.getProduct().getId(),
                cart.getQuantity(),
                product.getProductName(),
                product.getPrice()
        );
    }
}

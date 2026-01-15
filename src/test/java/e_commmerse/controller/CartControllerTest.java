package e_commmerse.controller;

import e_commmerse.dto.CartDTO;
import e_commmerse.service.CartService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CartController.class)
class CartControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CartService cartService;

    private CartDTO cartDTO;

    @BeforeEach
    void setUp() {
        cartDTO = new CartDTO();
        cartDTO.setId(1L);
        cartDTO.setUserId(1L);
        cartDTO.setProductId(1L);
        cartDTO.setQuantity(2);
        cartDTO.setProductName("Test Product");
        cartDTO.setPrice(99.99);
    }

    @Test
    void testAddToCart() throws Exception {
        when(cartService.addToCart(any(CartDTO.class))).thenReturn(cartDTO);

        mockMvc.perform(post("/api/cart")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"userId\":1,\"productId\":1,\"quantity\":2}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Item added to cart successfully"))
                .andExpect(jsonPath("$.data.userId").value(1))
                .andExpect(jsonPath("$.data.productId").value(1));

        verify(cartService, times(1)).addToCart(any(CartDTO.class));
    }

    @Test
    void testGetCartItem() throws Exception {
        when(cartService.getCartItem(1L)).thenReturn(cartDTO);

        mockMvc.perform(get("/api/cart/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Cart item retrieved successfully"))
                .andExpect(jsonPath("$.data.id").value(1))
                .andExpect(jsonPath("$.data.quantity").value(2));

        verify(cartService, times(1)).getCartItem(1L);
    }

    @Test
    void testGetCartByUserId() throws Exception {
        List<CartDTO> cartItems = Arrays.asList(cartDTO);
        when(cartService.getCartByUserId(1L)).thenReturn(cartItems);

        mockMvc.perform(get("/api/cart/user/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Cart items retrieved successfully"))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data[0].userId").value(1));

        verify(cartService, times(1)).getCartByUserId(1L);
    }

    @Test
    void testUpdateCartItem() throws Exception {
        when(cartService.updateCartItem(eq(1L), any(CartDTO.class))).thenReturn(cartDTO);

        mockMvc.perform(put("/api/cart/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"quantity\":5}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Cart item updated successfully"));

        verify(cartService, times(1)).updateCartItem(eq(1L), any(CartDTO.class));
    }

    @Test
    void testRemoveFromCart() throws Exception {
        doNothing().when(cartService).removeFromCart(1L);

        mockMvc.perform(delete("/api/cart/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Item removed from cart successfully"));

        verify(cartService, times(1)).removeFromCart(1L);
    }

    @Test
    void testClearCart() throws Exception {
        doNothing().when(cartService).clearCart(1L);

        mockMvc.perform(delete("/api/cart/clear/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Cart cleared successfully"));

        verify(cartService, times(1)).clearCart(1L);
    }
}

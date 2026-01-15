package e_commmerse.service;

import e_commmerse.dto.ProductDTO;
import e_commmerse.entity.Product;
import java.util.List;

/**
 * Service interface for Product operations
 */
public interface ProductService {
    
    ProductDTO createProduct(ProductDTO productDTO);
    
    ProductDTO getProductById(Long id);
    
    List<ProductDTO> getAllProducts();
    
    ProductDTO updateProduct(Long id, ProductDTO productDTO);
    
    void deleteProduct(Long id);
    
    List<ProductDTO> getProductsByCategory(String category);
}

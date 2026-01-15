package e_commmerse.controller;

import e_commmerse.dto.ProductDTO;
import e_commmerse.dto.ResponseDTO;
import e_commmerse.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * REST Controller for Product endpoints
 */
@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*", maxAge = 3600)
public class ProductController {
    
    @Autowired
    private ProductService productService;
    
    @PostMapping
    public ResponseEntity<ResponseDTO<ProductDTO>> createProduct(@RequestBody ProductDTO productDTO) {
        ProductDTO createdProduct = productService.createProduct(productDTO);
        ResponseDTO<ProductDTO> response = new ResponseDTO<ProductDTO>(true, "Product created successfully", createdProduct);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseDTO<ProductDTO>> getProductById(@PathVariable Long id) {
        ProductDTO product = productService.getProductById(id);
        ResponseDTO<ProductDTO> response = new ResponseDTO<ProductDTO>(true, "Product retrieved successfully", product);
        return ResponseEntity.ok()
                .cacheControl(CacheControl.maxAge(10, TimeUnit.MINUTES))
                .body(response);
    }
    
    @GetMapping
    public ResponseEntity<ResponseDTO<List<ProductDTO>>> getAllProducts() {
        List<ProductDTO> products = productService.getAllProducts();
        ResponseDTO<List<ProductDTO>> response = new ResponseDTO<List<ProductDTO>>(true, "Products retrieved successfully", products);
        return ResponseEntity.ok()
                .cacheControl(CacheControl.maxAge(5, TimeUnit.MINUTES))
                .body(response);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ResponseDTO<ProductDTO>> updateProduct(
            @PathVariable Long id,
            @RequestBody ProductDTO productDTO) {
        ProductDTO updatedProduct = productService.updateProduct(id, productDTO);
        ResponseDTO<ProductDTO> response = new ResponseDTO<ProductDTO>(true, "Product updated successfully", updatedProduct);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseDTO<Void>> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        ResponseDTO<Void> response = new ResponseDTO<Void>(true, "Product deleted successfully", null);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    @GetMapping("/category/{category}")
    public ResponseEntity<ResponseDTO<List<ProductDTO>>> getProductsByCategory(@PathVariable String category) {
        List<ProductDTO> products = productService.getProductsByCategory(category);
        ResponseDTO<List<ProductDTO>> response = new ResponseDTO<List<ProductDTO>>(true, "Products retrieved successfully", products);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}

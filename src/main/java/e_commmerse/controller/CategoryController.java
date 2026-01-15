package e_commmerse.controller;

import e_commmerse.dto.CategoryDTO;
import e_commmerse.dto.ResponseDTO;
import e_commmerse.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * REST Controller for Category endpoints
 */
@RestController
@RequestMapping("/api/categories")
@CrossOrigin(origins = "*", maxAge = 3600)
public class CategoryController {
    
    @Autowired
    private CategoryService categoryService;
    
    @PostMapping
    public ResponseEntity<ResponseDTO<CategoryDTO>> createCategory(@RequestBody CategoryDTO categoryDTO) {
        CategoryDTO createdCategory = categoryService.createCategory(categoryDTO);
        ResponseDTO<CategoryDTO> response = new ResponseDTO<CategoryDTO>(true, "Category created successfully", createdCategory);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ResponseDTO<CategoryDTO>> getCategoryById(@PathVariable Long id) {
        CategoryDTO category = categoryService.getCategoryById(id);
        ResponseDTO<CategoryDTO> response = new ResponseDTO<CategoryDTO>(true, "Category retrieved successfully", category);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    @GetMapping
    public ResponseEntity<ResponseDTO<List<CategoryDTO>>> getAllCategories() {
        List<CategoryDTO> categories = categoryService.getAllCategories();
        ResponseDTO<List<CategoryDTO>> response = new ResponseDTO<List<CategoryDTO>>(true, "Categories retrieved successfully", categories);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ResponseDTO<CategoryDTO>> updateCategory(
            @PathVariable Long id,
            @RequestBody CategoryDTO categoryDTO) {
        CategoryDTO updatedCategory = categoryService.updateCategory(id, categoryDTO);
        ResponseDTO<CategoryDTO> response = new ResponseDTO<CategoryDTO>(true, "Category updated successfully", updatedCategory);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseDTO<Void>> deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        ResponseDTO<Void> response = new ResponseDTO<Void>(true, "Category deleted successfully", null);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}

package e_commmerse.service;

import e_commmerse.dto.CategoryDTO;
import java.util.List;

/**
 * Service interface for Category operations
 */
public interface CategoryService {
    
    CategoryDTO createCategory(CategoryDTO categoryDTO);
    
    CategoryDTO getCategoryById(Long id);
    
    List<CategoryDTO> getAllCategories();
    
    CategoryDTO updateCategory(Long id, CategoryDTO categoryDTO);
    
    void deleteCategory(Long id);
}

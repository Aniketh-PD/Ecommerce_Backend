package com.ecommerce.ProductsService.services;

import com.ecommerce.ProductsService.exceptions.CategoryExistsException;
import com.ecommerce.ProductsService.models.Category;
import com.ecommerce.ProductsService.respositories.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }
    public Category getCategory(Long id){
        return null;
    }

    public List<Category> getAllCategories(){
        return categoryRepository.findAll();
    }

    public Category addCategory(Category category) throws CategoryExistsException {
        if(category.getId() != null) {
            Optional<Category> optionalCategory = categoryRepository.findById(category.getId());
            if (optionalCategory.isPresent()) {
                throw new CategoryExistsException(optionalCategory.get().getId(), "Category with given already exists");
            }
            category.setId(null);
        }
        return categoryRepository.save(category);
    }

    public Category updateCategory(Category category){
        return null;
    }

    public void deleteCategory(Long id){}
}

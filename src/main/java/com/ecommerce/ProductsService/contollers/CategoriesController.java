package com.ecommerce.ProductsService.contollers;

import com.ecommerce.ProductsService.exceptions.CategoryExistsException;
import com.ecommerce.ProductsService.exceptions.ProductExistsException;
import com.ecommerce.ProductsService.models.Category;
import com.ecommerce.ProductsService.models.Product;
import com.ecommerce.ProductsService.services.CategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/categories")
public class CategoriesController {
    private final CategoryService categoryService;

    public CategoriesController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    /*
    * need to change the return and parameter type to dto's
    * */
    @PostMapping()
    public ResponseEntity<Category> createCategory(@RequestBody Category category) throws CategoryExistsException {
        Category categoryToAdd = categoryService.addCategory(category);
        return new ResponseEntity<>(categoryToAdd, HttpStatus.CREATED);
    }
}

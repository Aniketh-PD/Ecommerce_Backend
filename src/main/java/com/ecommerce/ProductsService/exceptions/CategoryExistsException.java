package com.ecommerce.ProductsService.exceptions;

import com.ecommerce.ProductsService.models.Category;

public class CategoryExistsException extends Exception {
    public Long id;
    public CategoryExistsException(Long id, String message) {
        super(message);
        this.id = id;

    }
}

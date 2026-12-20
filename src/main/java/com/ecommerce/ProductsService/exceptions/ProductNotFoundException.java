package com.ecommerce.ProductsService.exceptions;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductNotFoundException extends Exception {
    public Long productId;
    public ProductNotFoundException(String message,Long productId) {
        super(message);
        this.productId = productId;
    }
}

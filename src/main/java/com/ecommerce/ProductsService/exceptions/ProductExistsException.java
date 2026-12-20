package com.ecommerce.ProductsService.exceptions;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductExistsException extends Exception {
    public Long productId;
    public ProductExistsException(String message , Long productId) {
        super(message);
        this.productId = productId;
    }
}

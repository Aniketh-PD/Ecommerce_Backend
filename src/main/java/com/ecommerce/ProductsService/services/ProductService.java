package com.ecommerce.ProductsService.services;

import com.ecommerce.ProductsService.exceptions.ProductExistsException;
import com.ecommerce.ProductsService.exceptions.ProductNotFoundException;
import com.ecommerce.ProductsService.models.Product;
import java.util.List;

public interface ProductService {
    Product getProductById (Long id) throws ProductNotFoundException;

    List<Product> getAllProducts();

    Product updateProduct(Long id,Product product);

    Product addProduct(Product product) throws ProductExistsException;

    void deleteProduct(Long id) throws ProductNotFoundException;
}

package com.ecommerce.ProductsService.services;

import com.ecommerce.ProductsService.exceptions.ProductExistsException;
import com.ecommerce.ProductsService.exceptions.ProductNotFoundException;
import com.ecommerce.ProductsService.models.Product;
import com.ecommerce.ProductsService.respositories.ProductRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
@Primary
public class SelfProductService implements ProductService {
    private final ProductRepository productRepository;

    public SelfProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    @Override
    public Product getProductById(Long id) throws ProductNotFoundException {
        Optional<Product> productOptional = productRepository.findById(id);
        if(productOptional.isEmpty()) {
            throw new ProductNotFoundException("Product with given id not found", id);
        }
        return productOptional.get();
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product updateProduct(Long id, Product product) {
        return null;
    }

    @Override
    public Product addProduct(Product product) throws ProductExistsException {
        if(product.getId() != null) {
            Optional<Product> productRepositoryById = productRepository.findById(product.getId());
            if (productRepositoryById.isPresent()) {
                throw new ProductExistsException("the product with given id already exists", product.getId());
            }
            product.setId(null);
        }
        return productRepository.save(product);
    }

    @Override
    public void deleteProduct(Long id) throws ProductNotFoundException{
        Optional<Product> productOptional = productRepository.findById(id);
        if(productOptional.isEmpty()) {
            throw new ProductNotFoundException("Product with given id not found", id);
        }
        productRepository.deleteById(id);
    }
}

package com.ecommerce.ProductsService.contollers;

import com.ecommerce.ProductsService.exceptions.ProductExistsException;
import com.ecommerce.ProductsService.exceptions.ProductNotFoundException;
import com.ecommerce.ProductsService.models.Product;
import com.ecommerce.ProductsService.services.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductsController {
    public ProductService productService;

    public ProductsController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/helloworld")
    public String hello(){
        return "Hello World!";
    }

    @GetMapping("/{productId}")
    public ResponseEntity<Product> getProductById(@PathVariable("productId") long productId) throws ProductNotFoundException {
        Product product = productService.getProductById(productId);
        return new ResponseEntity<>(product, HttpStatus.OK);
    }

    @PostMapping()
    public ResponseEntity<Product> createProduct(@RequestBody Product product) throws ProductExistsException {
        Product productToAdd = productService.addProduct(product);
        return new ResponseEntity<>(productToAdd, HttpStatus.CREATED);
    }

    @GetMapping()
    public ResponseEntity<List<Product>> getAllProducts(){
        List<Product> products = productService.getAllProducts();
        return new ResponseEntity<>(products,HttpStatus.OK);
    }
}

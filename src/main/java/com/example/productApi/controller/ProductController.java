package com.example.productApi.controller;

import com.example.productApi.dto.ProductRequest;
import com.example.productApi.entity.Product;
import com.example.productApi.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service)
    {
        this.service=service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product createProducts(@Valid @RequestBody ProductRequest request)
    {
        return service.createProduct(request);
    }

    @GetMapping
    List<Product> getAllProducts()
    {
        return service.getAllProducts();
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id)
    {
        return service.getProductById(id);
    }


    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id,@Valid @RequestBody ProductRequest request)
    {
     return service.updateProduct(id,request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public  void deleteProduct(@PathVariable Long id)
    {
        service.deleteProduct(id);

    }
}

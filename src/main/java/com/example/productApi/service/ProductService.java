package com.example.productApi.service;

import com.example.productApi.dto.ProductRequest;
import com.example.productApi.entity.Product;

import java.util.List;

public interface ProductService {
    public Product createProduct(ProductRequest request);
    List<Product> getAllProducts();
    public Product getProductById(Long id);
    public Product updateProduct(Long id,ProductRequest request);
    void   deleteProduct(Long id);
}

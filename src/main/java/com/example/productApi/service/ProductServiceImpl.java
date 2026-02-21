package com.example.productApi.service;

import com.example.productApi.dto.ProductRequest;
import com.example.productApi.entity.Product;
import com.example.productApi.exception.DuplicateProductException;
import com.example.productApi.exception.ProductNotFoundException;
import com.example.productApi.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService{


    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository)
    {
        this.repository=repository;
    }

    @Override
    public Product createProduct(ProductRequest request) {
       if(repository.existsByName(request.getName()))
       {
           throw new DuplicateProductException("product with this name already exists");
       }

       Product product=new Product();
       product.setName(request.getName());
       product.setDescription(request.getDescription());
       product.setPrice(request.getPrice());
       product.setQuantity(request.getQuantity());


       return repository.save(product);
    }

    @Override
    public List<Product> getAllProducts() {
       return repository.findAll();
    }

    @Override
    public Product getProductById(Long id) {
        return repository.findById(id).orElseThrow(()-> new ProductNotFoundException("product not found with id:"+id));
    }

    @Override
    public Product updateProduct(Long id, ProductRequest request) {
       Product existingProduct=repository.findById(id).orElseThrow(()-> new ProductNotFoundException("product not found with id:"+id));
       if(!existingProduct.getName().equals(request.getName()) && repository.existsByName(request.getName()))
       {
           throw new RuntimeException("product with this name is already exists");
       }
       existingProduct.setName(request.getName());
       existingProduct.setDescription(request.getDescription());
       existingProduct.setPrice(request.getPrice());
       existingProduct.setQuantity(request.getQuantity());

       return repository.save(existingProduct);
    }

    @Override
    public void deleteProduct(Long id) {
    Product product=repository.findById(id).orElseThrow(()-> new ProductNotFoundException("product not found with id:"+id));
    repository.delete(product);
    }
}

package com.example.productApi.dto;

import jakarta.validation.constraints.*;

public class ProductRequest {

    @NotBlank(message = "name is required")
    private String name;

    @Size(min = 5,max = 500,message = "message should be in between 5 to 500 words")
    private String description;


    @NotNull(message = "price is required")
    @Positive(message = "price must be greater then 0")
    private Double price;

    @NotNull(message = "quantity is required")
    @Min(value = 0,message = "Quantity cannot be zero")
    private Integer quantity;

    public ProductRequest() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}

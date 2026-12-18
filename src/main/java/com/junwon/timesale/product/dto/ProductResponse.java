package com.junwon.timesale.product.dto;

import com.junwon.timesale.product.domain.Product;

import java.time.LocalDateTime;

public class ProductResponse {
    
    private final Long id;
    private final String name;
    private final Integer price;
    private final String description;
    private final LocalDateTime createdAt;

    public ProductResponse(Long id, String name, int price, String description, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
        this.createdAt = createdAt;
    }

    //재사용성을 위해 정적 팩토리 메서드 사용
    public static ProductResponse from(Product product) {
        return new ProductResponse(
            product.getId(), 
            product.getName(), 
            product.getPrice(), 
            product.getDescription(), 
            product.getCreatedAt()
        );
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Integer getPrice() {
        return price;
    }
    
    public String getDescription() {
        return description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
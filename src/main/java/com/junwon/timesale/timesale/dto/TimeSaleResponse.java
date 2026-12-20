package com.junwon.timesale.timesale.dto;

import com.junwon.timesale.timesale.domain.TimeSale;

import java.time.LocalDateTime;

public class TimeSaleResponse {

    private final Long id;
    private final Long productId;
    private final int salePrice;
    private final LocalDateTime startAt;
    private final LocalDateTime endAt;
    private final LocalDateTime createdAt;

    public TimeSaleResponse(Long id, Long productId, int salePrice, LocalDateTime startAt, LocalDateTime endAt, LocalDateTime createdAt) {
        this.id = id;
        this.productId = productId;
        this.salePrice = salePrice;
        this.startAt = startAt;
        this.endAt = endAt;
        this.createdAt = createdAt;
    }

    public static TimeSaleResponse from(TimeSale timeSale) {
        return new TimeSaleResponse(
            timeSale.getId(),
            timeSale.getProductId(),
            timeSale.getSalePrice(),
            timeSale.getStartAt(),
            timeSale.getEndAt(),
            timeSale.getCreatedAt()
        );
    }

    public Long getId() {
        return id;
    }

    public Long getProductId() {
        return productId;
    }
    
    public int getSalePrice() {
        return salePrice;
    }

    public LocalDateTime getStartAt() {
        return startAt;
    }

    public LocalDateTime getEndAt() {
        return endAt;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
package com.junwon.timesale.timesale.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public class TimeSaleCreateRequest {

    @NotNull
    private Long productId;

    @NotNull@Min(0)
    private Integer salePrice;

    @NotNull
    private LocalDateTime startAt;

    @NotNull
    private LocalDateTime endAt;

    @AssertTrue(message = "시작 시간은 종료 시간보다 이전이어야 합니다.")
    public boolean isPeriodValid() {
        if (startAt == null || endAt == null) {
            return true;
        }
        return startAt.isBefore(endAt);
    }

    public Long getProductId() {
        return productId;
    }

    public Integer getSalePrice() {
        return salePrice;
    }

    public LocalDateTime getStartAt() {
        return startAt;
    }

    public LocalDateTime getEndAt() {
        return endAt;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public void setSalePrice(Integer salePrice) {
        this.salePrice = salePrice;
    }

    public void setStartAt(LocalDateTime startAt) {
        this.startAt = startAt;
    }

    public void setEndAt(LocalDateTime endAt) {
        this.endAt = endAt;
    }
}
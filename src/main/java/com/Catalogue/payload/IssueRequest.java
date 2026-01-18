package com.Catalogue.payload;

import lombok.*;

//@Data
//@NoArgsConstructor
//@AllArgsConstructor

public class IssueRequest {
    private Long consumerId;
    private Long productId;
    private int qty;

    public Long getConsumerId() {
        return consumerId;
    }

    public void setConsumerId(Long consumerId) {
        this.consumerId = consumerId;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }
}


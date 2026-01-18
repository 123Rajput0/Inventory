package com.Catalogue.Service;

public interface InventoryService {
    void issueProduct(Long consumerId, Long productId, int qty);
    void returnProduct(Long consumerId, Long productId, int qty);
}


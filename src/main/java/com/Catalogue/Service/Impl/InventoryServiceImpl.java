package com.Catalogue.Service.Impl;

import com.Catalogue.Entity.Inventory;
import com.Catalogue.Entity.Transaction;
import com.Catalogue.Repository.ConsumerRepository;
import com.Catalogue.Repository.InventoryRepository;
import com.Catalogue.Repository.TransactionRepository;
import com.Catalogue.Service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class InventoryServiceImpl implements InventoryService {

    @Autowired
    private InventoryRepository inventoryRepo;

    @Autowired
    private TransactionRepository transactionRepo;

    @Autowired
    private ConsumerRepository consumerRepo;

    @Override
    public void issueProduct(Long consumerId, Long productId, int qty) {
        if (!consumerRepo.existsById(consumerId)) {
            throw new RuntimeException("Consumer ID not found");
        }
        Inventory inv = inventoryRepo.findByProductId(productId);
        if (inv == null) {
            throw new RuntimeException("Product not found in inventory");
        }

        if (inv.getAvailableQuantity() < qty) {
            throw new RuntimeException("Insufficient stock");
        }

        inv.setAvailableQuantity(inv.getAvailableQuantity() - qty);
        inventoryRepo.save(inv);

        Transaction t = new Transaction();
        t.setConsumerId(consumerId);
        t.setProductId(productId);
        t.setTransactionType("ISSUE");
        t.setQuantity(qty);
        t.setTransactionDateTime(LocalDateTime.now());

        transactionRepo.save(t);
    }

    @Override
    public void returnProduct(Long consumerId, Long productId, int qty) {
        if (!consumerRepo.existsById(consumerId)) {
            throw new RuntimeException("Consumer ID not found");
        }

        Inventory inv = inventoryRepo.findByProductId(productId);
        if (inv == null) {
            throw new RuntimeException("Product not found in inventory");
        }
        inv.setAvailableQuantity(inv.getAvailableQuantity() + qty);
        inventoryRepo.save(inv);

        Transaction t = new Transaction();
        t.setConsumerId(consumerId);
        t.setProductId(productId);
        t.setTransactionType("RETURN");
        t.setQuantity(qty);
        t.setTransactionDateTime(LocalDateTime.now());

        transactionRepo.save(t);
    }
}


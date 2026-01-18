package com.Catalogue.Controller;

import com.Catalogue.Entity.Consumer;
import com.Catalogue.Entity.Inventory;
import com.Catalogue.Entity.Product;
import com.Catalogue.Repository.ConsumerRepository;
import com.Catalogue.Repository.InventoryRepository;
import com.Catalogue.Repository.ProductRepo;
import com.Catalogue.Service.InventoryService;
import com.Catalogue.payload.IssueRequest;
import com.Catalogue.payload.ReturnRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class InventoryController {

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private ConsumerRepository consumerRepo;

    @Autowired
    private InventoryRepository inventoryRepo;

    @Autowired
    private InventoryService inventoryService;

    @GetMapping("/products")//http://localhost:8082/api/products
     public List<Product> products() {
        return productRepo.findAll();
    }

    @GetMapping("/consumers") //http://localhost:8082/api/consumers
    public List<Consumer> consumers() {
        return consumerRepo.findAll();
    }

    @GetMapping("/stock/{productId}")//GET http://localhost:8082cm/api/stock/1

    public Inventory stock(@PathVariable Long productId) {
        return inventoryRepo.findByProductId(productId);
    }

//    @PostMapping("/issue")
//    public String issue(@RequestParam Long consumerId,
//                        @RequestParam Long productId,
//                        @RequestParam int qty) {
//        inventoryService.issueProduct(consumerId, productId, qty);
//        return "Issued Successfully";
//    }
      @PostMapping("/issue") //http://localhost:8082/api/issue
       public String issue(@RequestBody IssueRequest req) {
    inventoryService.issueProduct(
            req.getConsumerId (),
            req.getProductId(),
            req.getQty()
    );
    return "Issued Successfully";
}

    @PostMapping("/return")
    public String returns(@RequestBody ReturnRequest request) {

        inventoryService.returnProduct(
                request.getConsumerId(),
                request.getProductId(),
                request.getQty()
        );

        return "Returned Successfully";
    }


//    @PostMapping("/return")
//    public String returns(@RequestParam Long consumerId,
//                          @RequestParam Long productId,
//                          @RequestParam int qty) {
//        inventoryService.returnProduct(consumerId, productId, qty);
//        return "Returned Successfully";
//    }
}


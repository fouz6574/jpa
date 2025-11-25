package com.example.jpa.Controller;

import com.example.jpa.ApiResponse.ApiResponse;
import com.example.jpa.Model.MerchantStock;
import com.example.jpa.Service.MerchantService;
import com.example.jpa.Service.MerchantStockService;
import com.example.jpa.Service.ProductService;
import com.example.jpa.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/merchant-stock")
public class MerchantStockController {

    private final MerchantStockService merchantStockService;
    private final UserService userService;
    private final ProductService productService;
    private final MerchantService merchantService;

    @GetMapping("/get")
    public ResponseEntity<?> getMerchantStocks() {
        return ResponseEntity.status(200).body(merchantStockService.getMerchantStocks());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMerchantStock(@Valid @RequestBody MerchantStock merchantStock) {
        merchantStockService.addMerchantStock(merchantStock);
        return ResponseEntity.status(200).body(new ApiResponse("Merchant stock added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchantStock(@PathVariable String id, @Valid @RequestBody MerchantStock merchantStock) {

        boolean updated = merchantStockService.updateMerchantStock(id, merchantStock);

        if (updated) {
            return ResponseEntity.status(200).body(new ApiResponse("Merchant stock updated successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Merchant stock not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchantStock(@PathVariable String id) {

        boolean deleted = merchantStockService.deleteMerchantStock(id);

        if (deleted) {
            return ResponseEntity.status(200).body(new ApiResponse("Merchant stock deleted successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Merchant stock not found"));
    }

    @PutMapping("/add-stock/{productId}/{merchantId}/{amount}")
    public ResponseEntity<?> addStock(@PathVariable String productId, @PathVariable String merchantId, @PathVariable int amount) {

        boolean added = merchantStockService.addStock(productId, merchantId, amount);

        if (added) {
            return ResponseEntity.status(200).body(new ApiResponse("Stock added successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("MerchantStock not found"));
    }



    @GetMapping("/compare/{productId}")
    public ResponseEntity<?> compareMerchants(@PathVariable String productId) {

        ArrayList<String> result = merchantStockService.compareMerchantsSimple(productId);

        if (result.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("Product not found or no merchants sell it"));
        }

        return ResponseEntity.status(200).body(result);
    }

    @PutMapping("/freeze/{userId}/{productId}/{merchantId}")
    public ResponseEntity<?> freezeProduct(@PathVariable String userId, @PathVariable String productId, @PathVariable String merchantId) {

        String result = merchantStockService.freezeProduct(userId, productId, merchantId);

        switch (result) {

            case "Frozen successfully":
                return ResponseEntity.status(200).body(new ApiResponse("Frozen successfully"));

            case "User not found":
                return ResponseEntity.status(400).body(new ApiResponse("User not found"));

            case "Product not found":
                return ResponseEntity.status(400).body(new ApiResponse("Product not found"));

            case "Merchant not found":
                return ResponseEntity.status(400).body(new ApiResponse("Merchant not found"));

            case "Out of stock":
                return ResponseEntity.status(400).body(new ApiResponse("Out of stock"));

            default:
                return ResponseEntity.status(400).body(new ApiResponse("Unknown error"));
        }
    }

    @PutMapping("/unfreeze/{userId}/{productId}/{merchantId}")
    public ResponseEntity<?> unfreezeProduct(@PathVariable String userId, @PathVariable String productId, @PathVariable String merchantId) {

        String result = merchantStockService.unfreezeProduct(userId, productId, merchantId);

        switch (result) {

            case "Unfrozen successfully":
                return ResponseEntity.status(200).body(new ApiResponse("Unfrozen successfully"));

            case "User not found":
                return ResponseEntity.status(400).body(new ApiResponse("User not found"));

            case "Product not found":
                return ResponseEntity.status(400).body(new ApiResponse("Product not found"));

            case "Merchant not found":
                return ResponseEntity.status(400).body(new ApiResponse("Merchant not found"));

            default:
                return ResponseEntity.status(400).body(new ApiResponse("Unknown error"));
        }
    }

    @PostMapping("/shared-cart/{user1}/{user2}")
    public ResponseEntity<?> createSharedCart(@PathVariable String user1, @PathVariable String user2, @Valid @RequestBody ArrayList<String> productIds) {

        Object result = merchantStockService.createSharedCart(user1, user2, productIds);

        if (result instanceof String) {

            String msg = (String) result;

            if (msg.equals("User 1 not found")) {
                return ResponseEntity.status(400).body(new ApiResponse("User 1 not found"));
            }

            if (msg.equals("User 2 not found")) {
                return ResponseEntity.status(400).body(new ApiResponse("User 2 not found"));
            }

            if (msg.equals("Invalid product in list")) {
                return ResponseEntity.status(400).body(new ApiResponse("Invalid product in list"));
            }

            return ResponseEntity.status(400).body(new ApiResponse("Unknown error"));
        }

        return ResponseEntity.status(200).body(result);
    }

}

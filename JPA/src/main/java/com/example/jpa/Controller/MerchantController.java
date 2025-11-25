package com.example.jpa.Controller;

import com.example.jpa.ApiResponse.ApiResponse;
import com.example.jpa.Model.Merchant;
import com.example.jpa.Service.MerchantService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/merchant")
public class MerchantController {

    private final MerchantService merchantService;

    @GetMapping("/get")
    public ResponseEntity<?> getMerchants() {
        return ResponseEntity.status(200).body(merchantService.getMerchants());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMerchant(@Valid @RequestBody Merchant merchant) {

        String result = merchantService.addMerchant(merchant);

        switch (result) {

            case "added":
                return ResponseEntity.status(200)
                        .body(new ApiResponse("Merchant added successfully"));

            case "its duoplicte":
                return ResponseEntity.status(400)
                        .body(new ApiResponse("Merchant already exists"));

            default:
                return ResponseEntity.status(400)
                        .body(new ApiResponse("unknown error"));
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchant(@PathVariable String id,
                                            @Valid @RequestBody Merchant merchant) {

        String result = merchantService.updateMerchant(id, merchant);

        switch (result) {

            case "updated":
                return ResponseEntity.status(200)
                        .body(new ApiResponse("Merchant updated successfully"));

            case "not found":
                return ResponseEntity.status(400)
                        .body(new ApiResponse("Merchant not found"));

            default:
                return ResponseEntity.status(400)
                        .body(new ApiResponse("unknown error"));
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchant(@PathVariable String id) {

        String result = merchantService.deleteMerchant(id);

        switch (result) {

            case "deleted":
                return ResponseEntity.status(200)
                        .body(new ApiResponse("Merchant deleted successfully"));

            case "not found":
                return ResponseEntity.status(400)
                        .body(new ApiResponse("Merchant not found"));

            default:
                return ResponseEntity.status(400)
                        .body(new ApiResponse("unknown error"));
        }
    }
}

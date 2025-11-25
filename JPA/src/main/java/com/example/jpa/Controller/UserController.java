package com.example.jpa.Controller;

import com.example.jpa.ApiResponse.ApiResponse;
import com.example.jpa.Model.User;
import com.example.jpa.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/user")
public class UserController {

    private final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<?> getUsers() {
        return ResponseEntity.status(200).body(userService.getUsers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@Valid @RequestBody User user) {

        userService.addUser(user);
        return ResponseEntity.status(200).body(new ApiResponse("User added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable String id, @Valid @RequestBody User user) {

        boolean updated = userService.updateUser(id, user);

        if (updated) {
            return ResponseEntity.status(200).body(new ApiResponse("User updated successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("User not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable String id) {

        boolean deleted = userService.deleteUser(id);

        if (deleted) {
            return ResponseEntity.status(200).body(new ApiResponse("User deleted successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("User not found"));
    }


    @PutMapping("/buy/{userId}/{productId}/{merchantId}")
    public ResponseEntity<?> buyProduct(@PathVariable String userId, @PathVariable String productId, @PathVariable String merchantId) {

        String result = userService.buyProduct(userId, productId, merchantId);

        switch (result) {

            case "Success":
                return ResponseEntity.status(200).body(new ApiResponse("Product bought successfully"));

            case "User not found":
                return ResponseEntity.status(400).body(new ApiResponse("User ID is incorrect"));

            case "Product not found":
                return ResponseEntity.status(400).body(new ApiResponse("Product ID is incorrect"));

            case "Out of stock":
                return ResponseEntity.status(400).body(new ApiResponse("Product is out of stock"));

            case "Insufficient balance":
                return ResponseEntity.status(400).body(new ApiResponse("User balance is not enough"));

            case "Merchant stock not found":
                return ResponseEntity.status(400).body(new ApiResponse("Merchant does not sell this product"));

            default:
                return ResponseEntity.status(400).body(new ApiResponse("something went wrong"));
        }
    }
}

package com.example.jpa.Controller;

import com.example.jpa.ApiResponse.ApiResponse;
import com.example.jpa.Model.Category;
import com.example.jpa.Service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/category")
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping("/get")
    public ResponseEntity<?> getCategories() {
        return ResponseEntity.status(200).body(categoryService.getCategories());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCategory(@Valid @RequestBody Category category) {

        String result = categoryService.addCategory(category);

        switch (result) {
            case "added":
                return ResponseEntity.status(200).body(new ApiResponse("category added successfully"));

            case "its doublict":
                return ResponseEntity.status(400).body(new ApiResponse("category already exists"));

            default:
                return ResponseEntity.status(400).body(new ApiResponse("unknown error"));
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCategory(@PathVariable String id, @Valid @RequestBody Category category) {

        String result = categoryService.updateCategory(id, category);

        switch (result) {
            case "updated":
                return ResponseEntity.status(200).body(new ApiResponse("category updated successfully"));

            case "not found":
                return ResponseEntity.status(400).body(new ApiResponse("category not found"));

            default:
                return ResponseEntity.status(400).body(new ApiResponse("unknown error"));
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable String id) {

        String result = categoryService.deleteCategory(id);

        switch (result) {
            case "deleted":
                return ResponseEntity.status(200).body(new ApiResponse("category deleted successfully"));

            case "not found":
                return ResponseEntity.status(400).body(new ApiResponse("category not found"));

            default:
                return ResponseEntity.status(400).body(new ApiResponse("unknown error"));
        }
    }
}

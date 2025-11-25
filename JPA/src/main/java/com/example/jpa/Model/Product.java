package com.example.jpa.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Product {

    @Id
    @NotEmpty(message = "id must not be null")
    private String id;

    @NotEmpty(message = "name must not be empty")
    @Size(min = 3, message = "name must be more than 3 characters")
    private String name;

    @NotNull(message = "price must not be null")
    @Positive(message = "price must be positive")
    private Double price;

    @NotEmpty(message = "categoryId must not be null")
    private String categoryId;
}

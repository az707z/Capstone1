package com.example.capstone1.Model;

import com.fasterxml.jackson.annotation.JsonAlias;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Product {
    @NotBlank
    private String id;
    @NotBlank
    @Size(min = 4)
    private String name;
    @NotNull
    @Positive
    private Double price;
    @NotBlank
    private String categoryId;
}

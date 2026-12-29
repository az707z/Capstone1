package com.example.capstone1.Controller;

import com.example.capstone1.Api.ApiResponse;
import com.example.capstone1.Model.Category;
import com.example.capstone1.Model.User;
import com.example.capstone1.Service.CategoryService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/category")
@AllArgsConstructor

public class CategoryController {
    private final CategoryService categoryService;


    @GetMapping("/get")
    public ResponseEntity<?> getCategory() {
        ArrayList<Category> categories = categoryService.getCategories();
        return ResponseEntity.status(200).body(categories);
    }


    @PostMapping("/add")
    public ResponseEntity<?> addCategory(@RequestBody @Valid Category category, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        categoryService.addCategory(category);
        return ResponseEntity.status(200).body(new ApiResponse("Category added successfully."));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable String id) {
        Category category1 = categoryService.deleteCategory(id);

        if (category1 == null) {
            return ResponseEntity.status(400).body(new ApiResponse("Category not found."));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Category deleted successfully."));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCategory(@PathVariable String id, @RequestBody @Valid Category category, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        if (!id.equals(category.getId())) {
            return ResponseEntity.status(400).body(new ApiResponse("The ID in the URL must match the ID in the request body."));
        }

        Category category1 = categoryService.updateCategory(category, id);

        if (category1 != null) {
            return ResponseEntity.status(200).body(new ApiResponse("Category updated successfully."));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Category not found."));
    }


}
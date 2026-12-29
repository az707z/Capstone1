package com.example.capstone1.Controller;


import com.example.capstone1.Api.ApiResponse;
import com.example.capstone1.Model.Product;
import com.example.capstone1.Service.ProductService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/product")
@AllArgsConstructor
public class ProductController {
    private final ProductService productService;


    @GetMapping("/get")
    public ResponseEntity<?> getProducts() {
        ArrayList<Product> products = productService.getProducts();
        return ResponseEntity.status(200).body(products);
    }


    @PostMapping("/add")
    public ResponseEntity<?> addProduct(@RequestBody @Valid Product product, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        Product product1 = productService.addProduct(product);
        return ResponseEntity.status(200).body(new ApiResponse("Product added successfully."));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable String id) {
        Product deleted = productService.deleteProduct(id);

        if (deleted == null) {
            return ResponseEntity.status(400).body(new ApiResponse("Product not found."));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Product deleted successfully."));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable String id, @RequestBody @Valid Product product, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        if (!id.equals(product.getId())) {
            return ResponseEntity.status(400).body(new ApiResponse("The ID in the URL must match the ID in the request body."));
        }

        Product product1 = productService.updateProduct(product, id);

        if (product1 != null) {
            return ResponseEntity.status(200).body(new ApiResponse("Product updated successfully."));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Product not found."));
    }

    @GetMapping("/bulk-discount/{id}/{quantity}")
    public ResponseEntity<?> bulkDiscount(@PathVariable String id, @PathVariable int quantity){

        String totalPrice = productService.bulkDiscount(id,quantity);

        if(totalPrice == null){
            return ResponseEntity.status(400).body(new ApiResponse("Invalid product or quantity"));
        }

        return ResponseEntity.status(200).body(totalPrice);
    }
}

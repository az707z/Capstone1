package com.example.capstone1.Controller;


import com.example.capstone1.Api.ApiResponse;
import com.example.capstone1.Model.MerchantStock;
import com.example.capstone1.Service.MerchantStockService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/merchant-stock")
@AllArgsConstructor
public class MerchantStockController {
    private final MerchantStockService merchantStockService;


    @GetMapping("/get")
    public ResponseEntity<?> getMerchantStockService() {
        ArrayList<MerchantStock> merchantStocks = merchantStockService.getMerchantStocks();
        return ResponseEntity.status(200).body(merchantStocks);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMerchantStock(@RequestBody @Validated(MerchantStock.Create.class) MerchantStock merchantStock, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        MerchantStock merchantStock1 = merchantStockService.addMerchantStock(merchantStock);
        return ResponseEntity.status(200).body(new ApiResponse("Merchant stock added successfully."));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchantStock(@PathVariable String id) {
        MerchantStock merchantStock = merchantStockService.deleteMerchantStock(id);
        if (merchantStock == null) {
            return ResponseEntity.status(400).body(new ApiResponse("The Merchant Stock not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("The Merchant Stock deleted successfully."));

    }


    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchantStock(@PathVariable String id, @RequestBody @Valid MerchantStock merchantStock, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        if (!id.equals(merchantStock.getId())) {
            return ResponseEntity.status(400).body(new ApiResponse("The ID in the URL must match the ID in the request body."));
        }

        MerchantStock merchantStock1 = merchantStockService.updateMerchantStock(merchantStock, id);
        if (merchantStock1 != null) {
            return ResponseEntity.status(200).body(new ApiResponse("The Merchant Stock updated successfully."));

        }
        return ResponseEntity.status(400).body(new ApiResponse("The Merchant Stock Not Found...."));

    }


    @PutMapping("/add-stock/{productId}/{merchantId}/{amount}")
    public ResponseEntity<?> addStock(@PathVariable String productId,@PathVariable String merchantId,@PathVariable int amount) {
        MerchantStock merchantStock = merchantStockService.addStock(productId, merchantId, amount);
        if (merchantStock == null) {
            return ResponseEntity.status(400).body(new ApiResponse("Cannot add stock"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Stock added successfully"));
    }


    @GetMapping("/low-stock/{merchantId}")
    public ResponseEntity<?> lowStock(@PathVariable String merchantId){
        return ResponseEntity.status(200).body(merchantStockService.lowStock(merchantId));
    }
}
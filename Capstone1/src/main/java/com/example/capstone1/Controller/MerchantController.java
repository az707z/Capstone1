package com.example.capstone1.Controller;


import com.example.capstone1.Api.ApiResponse;
import com.example.capstone1.Model.Category;
import com.example.capstone1.Model.Merchant;
import com.example.capstone1.Model.Product;
import com.example.capstone1.Model.User;
import com.example.capstone1.Service.MerchantService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/merchant")
@AllArgsConstructor
public class MerchantController {
    private final MerchantService merchantService;


    @GetMapping("/get")
    public ResponseEntity<?> getMerchants() {
        ArrayList<Merchant> merchants = merchantService.getMerchant();
        return ResponseEntity.status(200).body(merchants);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMerchant(@RequestBody @Valid Merchant merchant, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        Merchant merchant1 = merchantService.addMerchant(merchant);
        return ResponseEntity.status(200).body(new ApiResponse("Merchant added successfully."));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchant(@PathVariable String id) {
        Merchant merchant1 = merchantService.deleteMerchant(id);

        if (merchant1 == null) {
            return ResponseEntity.status(400).body(new ApiResponse("Merchant not found."));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Merchant deleted successfully."));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchant(@PathVariable String id, @RequestBody @Valid Merchant merchant, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        if (!id.equals(merchant.getId())) {
            return ResponseEntity.status(400).body(new ApiResponse("The ID in the URL must match the ID in the request body."));
        }

        Merchant merchant1 = merchantService.updateMerchant(merchant, id);

        if (merchant1 != null) {
            return ResponseEntity.status(200).body(new ApiResponse("Merchant updated successfully."));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Merchant not found."));
    }
}

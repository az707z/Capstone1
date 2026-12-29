package com.example.capstone1.Controller;

import com.example.capstone1.Api.ApiResponse;
import com.example.capstone1.Model.MerchantStock;
import com.example.capstone1.Model.Product;
import com.example.capstone1.Model.User;
import com.example.capstone1.Service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/user")
@AllArgsConstructor

public class UserController {
    private final UserService userService;


    @GetMapping("/get")
    public ResponseEntity<?> getUsers() {
        ArrayList<User> users = userService.getUsers();
        return ResponseEntity.status(200).body(users);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUsers(@RequestBody @Valid User user, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        User user1 = userService.addUsers(user);
        return ResponseEntity.status(200).body(new ApiResponse("The user added successfully."));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable String id) {
        User user1= userService.deleteUser(id);

        if (user1 == null) {
            return ResponseEntity.status(400).body(new ApiResponse("User not found."));
        }

        return ResponseEntity.status(200).body(new ApiResponse("User deleted successfully."));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable String id, @RequestBody @Valid User user, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        if (!id.equals(user.getId())) {
            return ResponseEntity.status(400).body(new ApiResponse("The ID in the URL must match the ID in the request body."));
        }

        User user1 = userService.updateUser(user, id);

        if (user1 != null) {
            return ResponseEntity.status(200).body(new ApiResponse("User updated successfully."));
        }

        return ResponseEntity.status(400).body(new ApiResponse("User not found."));
    }

    @PostMapping("/buy/{userId}/{productId}/{merchantId}")
    public ResponseEntity<?> buyProduct(@PathVariable String userId, @PathVariable String productId ,@PathVariable String merchantId){

        MerchantStock merchantStock = userService.buyProduct(userId,productId,merchantId);

        if(merchantStock == null){
            return ResponseEntity.status(400).body(new ApiResponse("Cannot buy product"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Product purchased successfully"));
    }





    @PutMapping("/add-balance/{userId}/{amount}")
    public ResponseEntity<?> addBalance(@PathVariable String userId,
                                        @PathVariable double amount){

        User user = userService.addBalance(userId,amount);

        if(user == null){
            return ResponseEntity.status(400).body(new ApiResponse("Cannot add balance"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Balance added successfully"));
    }





    @GetMapping("/shop-within-budget/{userId}/{budget}")
    public ResponseEntity<?> shopWithinBudget(@PathVariable String userId, @PathVariable double budget){

        ArrayList<Product> view = userService.shoppingWithinBudget(userId, budget);

        if(view == null){
            return ResponseEntity.status(400).body(new ApiResponse("Invalid user or budget"));
        }

        if(view.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("No products within your budget"));
        }

        return ResponseEntity.status(200).body(view);
    }






    @PutMapping("/transfer/{senderId}/{receiverId}/{amount}")
    public ResponseEntity<?> transferBalance(@PathVariable String senderId,
                                             @PathVariable String receiverId,@PathVariable double amount){

        User result = userService.transferBalance(senderId,receiverId,amount);

        if(result == null){
            return ResponseEntity.status(400).body(new ApiResponse("Cannot transfer balance"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Balance transferred successfully"));
    }
}

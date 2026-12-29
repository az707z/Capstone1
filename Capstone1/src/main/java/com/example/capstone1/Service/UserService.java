package com.example.capstone1.Service;


import com.example.capstone1.Model.Merchant;
import com.example.capstone1.Model.MerchantStock;
import com.example.capstone1.Model.Product;
import com.example.capstone1.Model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class UserService {
    private final ProductService productService;
    private final MerchantService merchantService;
    private final MerchantStockService merchantStockService;
    ArrayList<User> users = new ArrayList<>();
    private ArrayList<Product> purchasedProducts = new ArrayList<>();

    public ArrayList<User> getUsers() {
        return users;
    }

    public User addUsers(User user) {

        users.add(user);
        return user;
    }


    public User deleteUser(String id) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId().equals(id)) {
                return users.remove(i);
            }
        }
        return null;
    }


    public User updateUser(User user, String id) {
        for (int f = 0; f < users.size(); f++) {
            if (users.get(f).getId().equals(id)) {
                return users.set(f, user);
            }
        }
        return null;
    }

    public MerchantStock buyProduct(String userId, String productId, String merchantId) {
        System.out.println(users.size());//I used these to check where the error was
        System.out.println(productService.getProducts().size());//I used these to check where the error was
        System.out.println(merchantService.getMerchant().size());//I used these to check where the error was
        System.out.println(merchantStockService.getMerchantStocks().size());//I used these to check where the error was
        for (User u : users) {
            if (u.getId().equals(userId)) {

                for (Product p : productService.getProducts()) {
                    if (p.getId().equals(productId)) {

                        if (u.getBalance() < p.getPrice()) {
                            return null;
                        }

                        for (Merchant m : merchantService.getMerchant()) {
                            if (m.getId().equals(merchantId)) {

                                for (MerchantStock ms : merchantStockService.getMerchantStocks()) {
                                    if (ms.getProductid().equals(productId) && ms.getMerchantId().equals(merchantId) && ms.getStock() > 0) {

                                        ms.setStock(ms.getStock() - 1);
                                        u.setBalance(u.getBalance() - p.getPrice());
                                        purchasedProducts.add(p);

                                        return ms;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }


    public User addBalance(String userId, double amount) {

        for (User u : users) {
            if (u.getId().equals(userId) && amount > 0) {

                u.setBalance(u.getBalance() + amount);
                return u;
            }
        }
        return null;
    }


    public ArrayList<Product> shoppingWithinBudget(String userId, double budget){

        ArrayList<Product> result = new ArrayList<>();

        for(User u : users){
            if(u.getId().equals(userId) && budget > 0){

                for(Product p : productService.getProducts()){
                    if(p.getPrice() <= budget && p.getPrice() <= u.getBalance()){
                        result.add(p);
                    }
                }
                return result;
            }
        }
        return null;
    }

    public User transferBalance(String senderId, String receiverId, double amount) {

        if (amount <= 0 || senderId.equals(receiverId)) {
            return null;
        }

        for (User sender : users) {
            if (sender.getId().equals(senderId)) {

                if (sender.getBalance() < amount) {
                    return null;
                }

                for (User receiver : users) {
                    if (receiver.getId().equals(receiverId)) {

                        sender.setBalance(sender.getBalance() - amount);
                        receiver.setBalance(receiver.getBalance() + amount);

                        return sender;
                    }
                }
            }
        }
        return null;
    }


}

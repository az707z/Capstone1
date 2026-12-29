package com.example.capstone1.Service;


import com.example.capstone1.Model.Product;
import com.example.capstone1.Model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class ProductService {

ArrayList<Product>products = new ArrayList<>();



public ArrayList<Product> getProducts(){
    return products;
}

    public Product addProduct(Product product){

        products.add(product);
        return product;
    }



    public Product deleteProduct(String id){
        for(int d = 0 ; d<products.size(); d++){
            if(products.get(d).getId().equals(id)){
                return products.remove(d);
            }
        }
        return null;
    }

    public Product updateProduct(Product product,String id){
        for(int f = 0; f < products.size();f++){
            if(products.get(f).getId().equals(id)){
                return products.set(f,product);
            }
        }
        return null;
    }


    public String bulkDiscount(String id, int quantity) {

        for (Product p : products) {
            if (p.getId().equals(id) && quantity > 0) {

                double total = p.getPrice() * quantity;
                double discount = 0;

                if (quantity >= 10) {
                    discount = total * 0.20;
                } else if (quantity >= 5) {
                    discount = total * 0.10;
                }

                double afterDiscount = total - discount;

                return "Price before discount: " + total +
                        "\n Discount: " + discount +
                        "\n Price after discount: " + afterDiscount;
            }

        }
        return null;
    }
}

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


    public double bulkDiscount(String id,int quantity){

        for(Product p:products){
            if(p.getId().equals(id) && quantity>0){

                double total = p.getPrice()*quantity;

                if(quantity>=10){
                    return total*0.80;
                }

                if(quantity>=5){
                    return total*0.90;
                }

                return total;
            }
        }
        return -1;
    }



}

package com.example.capstone1.Service;


import com.example.capstone1.Model.Category;
import com.example.capstone1.Model.Merchant;
import com.example.capstone1.Model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CategoryService {

    ArrayList<Category> categories = new ArrayList<>();

    public ArrayList<Category> getCategories() {
        return categories;
    }


    public Category addCategory(Category category){

        categories.add(category);
        return category;
    }



    public Category deleteCategory(String id){
        for(int a = 0 ; a <categories.size() ; a++){
            if(categories.get(a).getId().equals(id)){
                return categories.remove(a);
            }
        }
        return null;
    }

    public Category updateCategory(Category category,String id){
        for(int f = 0; f < categories.size();f++){
            if(categories.get(f).getId().equals(id)){
                return categories.set(f,category);
            }
        }
        return null;
    }





}

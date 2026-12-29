package com.example.capstone1.Service;


import com.example.capstone1.Model.Merchant;
import com.example.capstone1.Model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class MerchantService {

    ArrayList<Merchant> merchants = new ArrayList<>();

    public ArrayList<Merchant> getMerchant() {
        return merchants;
    }

    public Merchant addMerchant(Merchant merchant) {

        merchants.add(merchant);
        return merchant;
    }

    public Merchant deleteMerchant(String id) {
        for (int b = 0; b < merchants.size(); b++) {
            if (merchants.get(b).getId().equals(id)) {
                return merchants.remove(b);
            }
        }
return null;
    }

    public Merchant updateMerchant(Merchant merchant, String id){
        for(int f = 0; f < merchants.size();f++){
            if(merchants.get(f).getId().equals(id)){
                return merchants.set(f,merchant);
            }
        }
        return null;
    }



}

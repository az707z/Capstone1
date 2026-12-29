package com.example.capstone1.Service;


import com.example.capstone1.Model.MerchantStock;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;


@Service
@RequiredArgsConstructor
public class MerchantStockService {
    private final ProductService productService;
    private final MerchantService merchantService;

    ArrayList<MerchantStock> merchantStocks = new ArrayList<>();


    public ArrayList<MerchantStock> getMerchantStocks() {
        return merchantStocks;
    }


    public MerchantStock addMerchantStock(MerchantStock merchantStock) {

        merchantStocks.add(merchantStock);
        return merchantStock;
    }


    public MerchantStock deleteMerchantStock(String id) {
        for (int c = 0; c < merchantStocks.size(); c++) {
            if (merchantStocks.get(c).getId().equals(id)) {
                return merchantStocks.remove(c);
            }
        }
        return null;
    }


    public MerchantStock updateMerchantStock(MerchantStock merchantStock, String id) {
        for (int g = 0; g < merchantStocks.size(); g++) {
            if (merchantStocks.get(g).getId().equals(id)) {
                return merchantStocks.set(g, merchantStock);
            }
        }
        return null;
    }

    public MerchantStock addStock(String productId, String merchantId, int amount) {
        if (amount <= 0) {
            return null;
        }
        for (MerchantStock ms : merchantStocks) {
            if (ms.getProductid().equals(productId) && ms.getMerchantId().equals(merchantId)) {
                ms.setStock(ms.getStock() + amount);
                return ms;
            }
        }

        return null;
    }

    public ArrayList<MerchantStock> lowStock(String merchantId){
        ArrayList<MerchantStock> result = new ArrayList<>();

        for(MerchantStock m : merchantStocks){
            if(m.getMerchantId().equals(merchantId) && m.getStock() <= 5){
                result.add(m);
            }
        }
        return result;
    }
}

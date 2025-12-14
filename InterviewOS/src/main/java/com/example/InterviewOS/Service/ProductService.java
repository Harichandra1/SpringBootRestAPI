package com.example.InterviewOS.Service;

import com.example.InterviewOS.Model.Products;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {

    List<Products> listProductCurrent = new ArrayList<>( Arrays.asList(
        new Products(101,"Fan",1000),
        new Products(102,"Remote",2000),
        new Products(103,"Frok",200)

    ));

    public List<Products> getAllproducts(){
        return listProductCurrent;
    }

    public Products getProducts(int id){
//         for(int i =0 ;i < listProductCurrent.size();i++){
//            if(listProductCurrent.get(i).getProdId() == id){
//                return listProductCurrent.get(i);
//            }
//
//        }
         for(Products p : listProductCurrent){
             if(p.getProdId() == id){
                 return p;
             }
         }
        return null;
    }

    public void addProducts(Products prod){
        listProductCurrent.add(prod);
    }

    public void updateProducts(int id, int newPrice) throws Exception {
        Products p = getProducts(id);

        try {
            p.setPrice(newPrice);
        } catch (Exception e) {
            throw new UnsupportedOperationException(e);
        }

    }

    public void deleteProducts(int id){
        listProductCurrent.removeIf(products -> products.getProdId() == id);
    }

}

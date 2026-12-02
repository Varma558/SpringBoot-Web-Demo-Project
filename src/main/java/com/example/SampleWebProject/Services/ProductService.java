package com.example.SampleWebProject.Services;
import com.example.SampleWebProject.Repository.ProductRepo;
import com.example.SampleWebProject.View.Products;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
@Service
public class ProductService {
    @Autowired
    ProductRepo repo;
//    List<Products> products = new ArrayList<>(Arrays.asList(
//            new Products(101,"Iphone",100000),
//            new Products(102,"Oneplus",800000),
//            new Products(103,"Samsung",90000)));
    public List<Products> getProduct(){
        return repo.findAll();
    }
    public Products getProductById(int PrdId){
        return repo.findById(PrdId).orElse(new Products());
//                products.stream()
//                .filter(p -> p.getPrdId() == PrdId)
//                .findFirst().get();
    }
    public void addPrd(Products prd){
//        products.add(prd);
            repo.save(prd);
    }

    public void updatePrd(Products prd) {
//        int index=0;
//        for(int i=0;i<products.size();i++){
//            if(products.get(i).getPrdId()==prd.getPrdId()){
//                index=i;
//            }
//        }
//        products.set(index,prd);
        repo.save(prd);
    }

    public void deletePrdById(int PrdId) {
//        int index=0;
//        for(int i=0;i<products.size();i++){
//            if(products.get(i).getPrdId()==PrdId){
//                index=i;
//            }
//        }
//        products.remove(index);
        repo.deleteById(PrdId);
    }
}

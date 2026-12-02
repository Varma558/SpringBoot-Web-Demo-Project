package com.example.SampleWebProject.Controller;


import com.example.SampleWebProject.Services.ProductService;
import com.example.SampleWebProject.View.Products;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;
@RestController
public class ProductController {
    @Autowired
    ProductService service;
    @GetMapping ("/products")
    public List<Products> getProducts(){
        return service.getProduct();
    }
    @GetMapping ("/products/{PrdId}")
    public Products getProductById(@PathVariable int PrdId){
        return service.getProductById(PrdId);
    }
    @PostMapping("/products")
    public void addPrd(@RequestBody Products prd){
        service.addPrd(prd);
    }
    @PutMapping ("/products")
    public void updatePrd(@RequestBody Products prd){
        service.updatePrd(prd);
    }
    @DeleteMapping("/products/{PrdId}")
    public void deletePrdById(@PathVariable int PrdId){
        service.deletePrdById(PrdId);
    }
}

package com.example.InterviewOS.Controller;

import com.example.InterviewOS.Model.Products;
import com.example.InterviewOS.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v2")
public class ProductsController {

    @Autowired
    public ProductService productService;

    @GetMapping("/Products/{id}")
    public Products getting(@PathVariable int id){
        return productService.getProducts(id);
    }

    @GetMapping("/Products")
    public List<Products> returnAllProducts(){
        return productService.getAllproducts();
    }

    @PostMapping("/Product/adding")
    public void addingProducts(@RequestBody Products prod){
        productService.addProducts(prod);
    }

    @PutMapping("Products/updating")
    public void updatingProducts(@RequestParam int id,@RequestParam int price) throws Exception {
        productService.updateProducts(id,price);
    }
    @DeleteMapping("Products/del/{id}")
    public void deleteProducts(@PathVariable int id){
        productService.deleteProducts(id);
    }
}

package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    private ProductRepo repo;

    @GetMapping("/{id}")
    public Product getproductById(@PathVariable Long id){
        return repo.findById(id).orElseThrow();
    }

    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product product){
        return new ResponseEntity<>(repo.save(product),HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts(){
        return new ResponseEntity<>(repo.findAll(),HttpStatus.OK);
    }

        @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        return repo.findById(id)
                .map(existing -> {
                    product.setProductId(id);
                    Product updated = repo.save(product);
                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }

@GetMapping("/category/{categoryName}")
    public ResponseEntity<List<Product>> getProductsByCategory(@PathVariable String categoryName) {
        List<Product> products = repo.findByCategoryCategoryName(categoryName);
        if (products.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                    .body(null); // Day12_testGetProductsBycategoryName expects empty list if none
        }
        return ResponseEntity.ok(products); // returns list of products
    }

    // GET product by name
    @GetMapping("/name/{productName}")
    public ResponseEntity<?> getProductByName(@PathVariable String productName) {
        return repo.findByProductName(productName)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("No products found with name: " + productName));
    }


}

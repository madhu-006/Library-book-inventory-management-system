package com.examly.springapp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.examly.springapp.model.Product;

@Repository   
public interface ProductRepo extends JpaRepository<Product, Long> {
    List<Product> findByCategoryCategoryName(String categoryName);
    Optional<Product> findByProductName(String productName);
}

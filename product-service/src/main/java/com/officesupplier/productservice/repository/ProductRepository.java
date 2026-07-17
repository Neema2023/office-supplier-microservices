package com.officesupplier.productservice.repository;

import com.officesupplier.productservice.entity.Category;
import com.officesupplier.productservice.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    boolean existsByName(String name);

    Optional<Product> findByName(String name);

    List<Product> findByCategory(Category category);

    List<Product> findByAvailableTrue();

    List<Product> findByNameContainingIgnoreCase(String keyword);

}
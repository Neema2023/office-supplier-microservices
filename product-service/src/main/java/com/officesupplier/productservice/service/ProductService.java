package com.officesupplier.productservice.service;

import com.officesupplier.productservice.dto.request.ProductRequest;
import com.officesupplier.productservice.dto.response.ProductResponse;
import com.officesupplier.productservice.entity.Category;

import java.util.List;

public interface ProductService {

    ProductResponse createProduct(ProductRequest request);

    List<ProductResponse> getAllProducts();

    ProductResponse getProductById(Long id);

    ProductResponse updateProduct(Long id, ProductRequest request);

    void deleteProduct(Long id);

    List<ProductResponse> getProductsByCategory(Category category);

    List<ProductResponse> searchProducts(String keyword);

    List<ProductResponse> getAvailableProducts();

}
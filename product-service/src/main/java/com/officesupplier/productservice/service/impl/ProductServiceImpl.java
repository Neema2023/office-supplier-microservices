package com.officesupplier.productservice.service.impl;

import com.officesupplier.productservice.dto.request.ProductRequest;
import com.officesupplier.productservice.dto.response.ProductResponse;
import com.officesupplier.productservice.entity.Category;
import com.officesupplier.productservice.entity.Product;
import com.officesupplier.productservice.exception.ProductAlreadyExistsException;
import com.officesupplier.productservice.exception.ProductNotFoundException;
import com.officesupplier.productservice.mapper.ProductMapper;
import com.officesupplier.productservice.repository.ProductRepository;
import com.officesupplier.productservice.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public ProductResponse createProduct(ProductRequest request) {

        if (productRepository.existsByName(request.getName())) {
            throw new ProductAlreadyExistsException("Product already exists");
        }

        Product product = productMapper.toEntity(request);

        product = productRepository.save(product);

        return productMapper.toResponse(product);
    }

    @Override
    public List<ProductResponse> getAllProducts() {

        return productRepository.findAll()
                .stream()
                .map(productMapper::toResponse)
                .toList();
    }

    @Override
    public ProductResponse getProductById(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException("Product not found"));

        return productMapper.toResponse(product);
    }

    @Override
    public ProductResponse updateProduct(Long id, ProductRequest request) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException("Product not found"));

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setCategory(request.getCategory());
        product.setBrand(request.getBrand());
        product.setQuantity(request.getQuantity());
        product.setImageUrl(request.getImageUrl());
        product.setAvailable(request.getQuantity() > 0);

        product = productRepository.save(product);

        return productMapper.toResponse(product);
    }

    @Override
    public void deleteProduct(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException("Product not found"));

        productRepository.delete(product);
    }

    @Override
    public List<ProductResponse> getProductsByCategory(Category category) {

        return productRepository.findByCategory(category)
                .stream()
                .map(productMapper::toResponse)
                .toList();
    }

    @Override
    public List<ProductResponse> searchProducts(String keyword) {

        return productRepository.findByNameContainingIgnoreCase(keyword)
                .stream()
                .map(productMapper::toResponse)
                .toList();
    }

    @Override
    public List<ProductResponse> getAvailableProducts() {

        return productRepository.findByAvailableTrue()
                .stream()
                .map(productMapper::toResponse)
                .toList();
    }

}
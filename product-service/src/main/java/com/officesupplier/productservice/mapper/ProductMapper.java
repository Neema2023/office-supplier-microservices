package com.officesupplier.productservice.mapper;

import com.officesupplier.productservice.dto.request.ProductRequest;
import com.officesupplier.productservice.dto.response.ProductResponse;
import com.officesupplier.productservice.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toEntity(ProductRequest request) {

        return Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .category(request.getCategory())
                .brand(request.getBrand())
                .quantity(request.getQuantity())
                .imageUrl(request.getImageUrl())
                .available(request.getQuantity() > 0)
                .build();
    }

    public ProductResponse toResponse(Product product) {

        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .category(product.getCategory())
                .brand(product.getBrand())
                .quantity(product.getQuantity())
                .imageUrl(product.getImageUrl())
                .build();
    }

}
package com.officesupplier.productservice.dto.response;

import com.officesupplier.productservice.entity.Category;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class ProductResponse {

    private Long id;

    private String name;

    private String description;

    private BigDecimal price;

    private Category category;

    private String brand;

    private Integer quantity;

    private String imageUrl;

}
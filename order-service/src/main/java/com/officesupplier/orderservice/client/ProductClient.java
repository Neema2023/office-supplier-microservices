package com.officesupplier.orderservice.client;

import com.officesupplier.orderservice.dto.response.ProductResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class ProductClient {

    private final RestTemplate restTemplate;

    public ProductResponse getProductById(Long id) {

        String url = "http://PRODUCT-SERVICE/api/products/" + id;

        return restTemplate.getForObject(url, ProductResponse.class);
    }

}
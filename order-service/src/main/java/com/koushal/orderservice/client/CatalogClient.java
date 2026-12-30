package com.koushal.orderservice.client;

import com.koushal.orderservice.client.dto.ProductResponseDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class CatalogClient {

    private final RestClient restClient;

    public CatalogClient(RestClient.Builder builder,
                         @Value("${services.catalog.base-url}")String baseUrl) {

        this.restClient = builder.baseUrl(baseUrl).build();
    }

    public ProductResponseDto getProductById(Long productId) {

        return restClient.get()
                .uri("/api/products/{id}", productId)
                .retrieve()
                .body(ProductResponseDto.class);
    }
}

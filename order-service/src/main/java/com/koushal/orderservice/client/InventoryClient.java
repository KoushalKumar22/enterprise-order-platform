
package com.koushal.orderservice.client;

import com.koushal.orderservice.client.dto.InventoryResponseDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class InventoryClient {

    private final RestClient restClient;

    public InventoryClient(
            RestClient.Builder builder,
            @Value("${services.inventory.base-url}") String baseUrl) {

        this.restClient = builder
                .baseUrl(baseUrl)
                .build();
    }

    public InventoryResponseDto getInventoryByProductId(Long productId) {

        return restClient.get()
                .uri("/api/inventory/product/{productId}", productId)
                .retrieve()
                .body(InventoryResponseDto.class);
    }
}

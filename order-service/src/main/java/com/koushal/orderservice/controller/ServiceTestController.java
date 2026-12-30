
package com.koushal.orderservice.controller;

import com.koushal.orderservice.client.CatalogClient;
import com.koushal.orderservice.client.InventoryClient;
import com.koushal.orderservice.client.dto.ProductResponseDto;
import com.koushal.orderservice.client.dto.InventoryResponseDto;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/test")
public class ServiceTestController {

    private final CatalogClient catalogClient;
    private final InventoryClient inventoryClient;

    public ServiceTestController(
            CatalogClient catalogClient,
            InventoryClient inventoryClient) {
        this.catalogClient = catalogClient;
        this.inventoryClient = inventoryClient;
    }

    @GetMapping("/product/{productId}")
    public Map<String, Object> testServiceCommunication(@PathVariable Long productId) {

        ProductResponseDto product = catalogClient.getProductById(productId);
        InventoryResponseDto inventory = inventoryClient.getInventoryByProductId(productId);

        return Map.of("product", product, "inventory", inventory);
    }
}

package com.nalakadinesh.microservice.product.dto;

import java.math.BigDecimal;

public record ProductRequest(String id, String description, String name, BigDecimal price) {
}

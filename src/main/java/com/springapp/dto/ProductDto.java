package com.springapp.dto;

public record ProductDto(
        int productId,
        String categoryName,
        String vendorName
) {
}

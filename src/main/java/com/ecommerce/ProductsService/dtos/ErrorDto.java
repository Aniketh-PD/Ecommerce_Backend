package com.ecommerce.ProductsService.dtos;

import java.time.LocalDateTime;

public record ErrorDto(int status, String error, String message, LocalDateTime timestamp, Long productId) {
}

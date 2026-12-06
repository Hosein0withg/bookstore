package com.hosein.bookstore.dto;

import jakarta.validation.constraints.*;

public record BookRequest(
        @NotBlank(message = "Name is required")
        String name,
        @NotBlank(message = "ISBN is required")
        String isbn,
        @NotNull(message = "Price is required")
        @Positive(message = "Price must be more than zero")
        Long price,
        @NotNull(message = "Stock is required")
        @Min(value = 0, message = "Stock can't be negative")
        Integer stock
) {
}
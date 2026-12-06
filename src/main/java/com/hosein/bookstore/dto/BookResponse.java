package com.hosein.bookstore.dto;

public record BookResponse(
    Long id,
    String name,
    String isbn,
    Long price,
    Integer stock
) {
}

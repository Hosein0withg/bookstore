package com.hosein.bookstore.dto;

import java.io.Serializable;

public record BookResponse(
    Long id,
    String name,
    String isbn,
    Long price,
    Integer stock
) implements Serializable {
}

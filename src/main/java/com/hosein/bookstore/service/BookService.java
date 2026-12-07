package com.hosein.bookstore.service;

import com.hosein.bookstore.dto.BookRequest;
import com.hosein.bookstore.dto.BookResponse;
import com.hosein.bookstore.entity.Book;
import com.hosein.bookstore.exception.BookNotFoundException;
import com.hosein.bookstore.exception.DuplicateIsbnException;
import com.hosein.bookstore.repository.BookRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Transactional
    @CacheEvict(value = "books", allEntries = true)
    public BookResponse createBook(BookRequest bookRequest) {
        if (bookRepository.findByIsbn(bookRequest.isbn()).isPresent()) {
            throw new DuplicateIsbnException("Book with ISBN " + bookRequest.isbn() + " already exists");
        }

        Book book = new Book(
                bookRequest.name(),
                bookRequest.isbn(),
                bookRequest.price(),
                bookRequest.stock());

        return mapToResponse(bookRepository.save(book));
    }

    @Transactional
    @CacheEvict(value = "books", allEntries = true)
    public BookResponse updateBook(Long id, BookRequest bookRequest) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found with id: " + id));

        bookRepository.findByIsbn(bookRequest.isbn())
                .ifPresent(existingBook -> {
                    if (!existingBook.getId().equals(id)) {
                        throw new DuplicateIsbnException("ISBN " + bookRequest.isbn() + " is already in use");
                    }
                });

        book.setName(bookRequest.name());
        book.setIsbn(bookRequest.isbn());
        book.setPrice(bookRequest.price());
        book.setStock(bookRequest.stock());

        return mapToResponse(bookRepository.save(book));
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "books", key = "#name.toLowerCase()")
    public List<BookResponse> getBooksByName(String name) {
        return bookRepository.findByNameContainingIgnoreCase(name)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private BookResponse mapToResponse(Book book) {
        return new BookResponse(
                book.getId(),
                book.getName(),
                book.getIsbn(),
                book.getPrice(),
                book.getStock());
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "books", key = "'isbn:' + #isbn")
    public BookResponse getBookByIsbn(String isbn) {
        Book book = bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new BookNotFoundException("Book not found with ISBN: " + isbn));
        return mapToResponse(book);
    }
}

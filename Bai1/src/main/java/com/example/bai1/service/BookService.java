package com.example.bai1.service;

import com.example.bai1.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {
    private final List<Book> books = new ArrayList<>();
    private final AtomicLong currentId = new AtomicLong(0);

    public List<Book> findAll() {
        return books;
    }

    public Optional<Book> findById(Long id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst();
    }

    public Book create(Book book) {
        book.setId(currentId.incrementAndGet());
        books.add(book);
        return book;
    }

    public Optional<Book> update(Long id, Book updatedBook) {
        return findById(id)
                .map(book -> {
                    book.setTitle(updatedBook.getTitle());
                    book.setAuthor(updatedBook.getAuthor());
                    book.setPrice(updatedBook.getPrice());
                    return book;
                });
    }

    public boolean delete(Long id) {
        return books.removeIf(book -> book.getId().equals(id));
    }
}

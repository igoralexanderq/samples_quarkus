package com.drakium.demo;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.PathParam;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class BookRepository {
    public List<Book> getAllBooks() {
        return List.of(
                new Book(1, "1984", "George Orwell", 1949, "Dystopian"),
                new Book(2, "To Kill a Mockingbird", "Harper Lee", 1960, "Fiction"),
                new Book(3, "The Great Gatsby", "F. Scott Fitzgerald", 1925, "Classic"));
    }

    public Optional<Book> getBook(@PathParam("id") int id) {
        return getAllBooks().stream().filter(book -> book.id == id).findFirst();
    }

}

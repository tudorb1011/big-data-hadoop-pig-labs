package com.library.library.controllers;

import com.library.library.models.Book;
import com.library.library.payload.MessageResponse;
import com.library.library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    BookRepository bookRepository;

    // Public - anyone can see all books
    @GetMapping("/all")
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // USER, MODERATOR, ADMIN - borrow a book
    @PutMapping("/borrow/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('MODERATOR') or hasRole('ADMIN')")
    public ResponseEntity<?> borrowBook(@PathVariable String id) {
        Optional<Book> bookData = bookRepository.findById(id);
        if (bookData.isPresent()) {
            Book book = bookData.get();
            if (!book.isAvailable()) {
                return ResponseEntity.badRequest().body(new MessageResponse("Error: Book is already borrowed!"));
            }
            book.setAvailable(false);
            bookRepository.save(book);
            return ResponseEntity.ok(book);
        }
        return ResponseEntity.notFound().build();
    }

    // USER, MODERATOR, ADMIN - return a book
    @PutMapping("/return/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('MODERATOR') or hasRole('ADMIN')")
    public ResponseEntity<?> returnBook(@PathVariable String id) {
        Optional<Book> bookData = bookRepository.findById(id);
        if (bookData.isPresent()) {
            Book book = bookData.get();
            book.setAvailable(true);
            bookRepository.save(book);
            return ResponseEntity.ok(book);
        }
        return ResponseEntity.notFound().build();
    }

    // MODERATOR, ADMIN - add a book
    @PostMapping("/add")
    @PreAuthorize("hasRole('MODERATOR') or hasRole('ADMIN')")
    public ResponseEntity<?> addBook(@RequestBody Book book) {
        Book newBook = bookRepository.save(new Book(book.getTitle(), book.getAuthor()));
        return ResponseEntity.ok(newBook);
    }

    // ADMIN only - delete a book
    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteBook(@PathVariable String id) {
        bookRepository.deleteById(id);
        return ResponseEntity.ok(new MessageResponse("Book deleted successfully!"));
    }
}

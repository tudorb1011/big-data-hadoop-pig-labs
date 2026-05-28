package com.library.library.repository;

import com.library.library.models.Book;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface BookRepository extends MongoRepository<Book, String> {
    List<Book> findByAvailable(boolean available);
}

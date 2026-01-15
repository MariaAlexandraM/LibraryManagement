package com.example.project.repository;

import com.example.project.model.Book;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends CrudRepository<Book, Long> {
    List<Book> findBooksByTitleContaining(String title);
    List<Book> findBooksByGenreContaining(String genre);
}

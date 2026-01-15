package com.example.project.service;

import com.example.project.dto.BookCreationDTO;
import com.example.project.dto.BookDTO;
import com.example.project.model.Book;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public interface BookService {
    List<BookDTO> findAll();
    BookDTO findBookById(Long id);
    BookDTO saveBook(BookCreationDTO bookDto);
    BookDTO updateBook(BookDTO bookDto);
    boolean deleteBook(Long id);
    List<BookDTO> findBooksByTitle(String title);
    List<BookDTO> findBooksByGenre(String genre);

    List<BookDTO> findBooksWhereStockIsGreaterThanZero();
}
package com.example.project.service.implementation;

import com.example.project.dto.BookCreationDTO;
import com.example.project.dto.BookDTO;
import com.example.project.mapper.BookMapper;
import com.example.project.model.Book;
import com.example.project.repository.BookRepository;
import com.example.project.service.BookService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * BookServiceImplementation provides the concrete implementation of the BookService interface.
 */
@Service
@Transactional
public class BookServiceImplementation implements BookService {

    private final BookRepository bookRepository;

    /**
     * Constructs a BookServiceImplementation with the specified BookRepository.
     *
     * @param bookRepository the BookRepository to be used by the BookServiceImplementation
     */
    public BookServiceImplementation(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }


    /**
     * Fetches all books.
     *
     * @return a list of all books
     */
    @Override
    public List<BookDTO> findAll() {
        return ((List<Book>)bookRepository.findAll()).stream()
                .map(BookMapper::toDto)
                .collect(Collectors.toList());
    }


    /**
     * Finds a book by their id.
     *
     * @param id the id of the book to find
     * @return the found book
     */
    @Override
    public BookDTO findBookById(Long id) {
        Book book = bookRepository.findById(id).orElseThrow();
        return BookMapper.toDto(book);
    }

    /**
     * Saves a book.
     *
     * @param bookDto the book to save
     * @return the saved book
     */
    @Override
    public BookDTO saveBook(BookCreationDTO bookDto) {
        Book book = BookMapper.toCreationEntity(bookDto);
        Book savedBook = bookRepository.save(book);
        return BookMapper.toDto(savedBook);
    }

    /**
     * Updates a book and checks for existence of new values.
     *
     * @param bookDto the book to update
     * @return the updated book
     */
    @Override
    public BookDTO updateBook(BookDTO bookDto) {
        boolean exists = bookRepository.findById(bookDto.getId()).isPresent();
        if(exists) {
            Book bookToBeUpdated = bookRepository.findById(bookDto.getId()).get();
            if(bookDto.getTitle() != null) {
                bookToBeUpdated.setTitle(bookDto.getTitle());
            }
            if(bookDto.getGenre() != null) {
                bookToBeUpdated.setGenre(bookDto.getGenre());
            }
            if(bookDto.getStock() >= 0) {
                bookToBeUpdated.setStock(bookDto.getStock());
            }
            Book updatedBook = bookRepository.save(bookToBeUpdated);
            return BookMapper.toDto(updatedBook);
        }
        return null;
    }


    /**
     * Deletes a book.
     *
     * @param id the id of the book to delete
     * @return true if the book was deleted, false otherwise
     */
    @Override
    public boolean deleteBook(Long id) {
        boolean exists = bookRepository.findById(id).isPresent();
        if(exists) {
            bookRepository.deleteById(id);
            return true;
        }
        return false;
    }

    /**
     * Finds books by their title.
     *
     * @param title the title of the book to find
     * @return a list of found books
     */
    @Override
    public List<BookDTO> findBooksByTitle(String title) {
        return bookRepository.findBooksByTitleContaining(title.trim())
                .stream()
                .map(BookMapper::toDto)
                .collect(Collectors.toList());
    }

    /**
     * Finds books by their genre.
     *
     * @param genre the genre of the book to find
     * @return a list of found books
     */
    @Override
    public List<BookDTO> findBooksByGenre(String genre) {
        return bookRepository.findBooksByGenreContaining(genre.trim())
                .stream()
                .map(BookMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<BookDTO> findBooksWhereStockIsGreaterThanZero() {
        List<Book> books = (List<Book>) bookRepository.findAll();
        return books.stream()
                .filter(book -> book.getStock() > 0)
                .map(BookMapper::toDto)
                .collect(Collectors.toList());
    }

}
package com.example.project.controller;

import com.example.project.dto.BookCreationDTO;
import com.example.project.dto.BookDTO;
import com.example.project.exceptions.ApiExceptionResponse;
import com.example.project.model.Book;
import com.example.project.service.BookService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * BookController handles all the HTTP requests related to books.
 */
@CrossOrigin
@RestController
@RequestMapping("/book")
@Tag(name = "Book", description = "Book Api")
@Validated
public class BookController {
    private final BookService bookService;

    /**
     * Constructs a BookController with the specified BookService.
     *
     * @param bookService the BookService to be used by the BookController
     */
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    /**
     * Handles the request to fetch all books.
     *
     * @return a ResponseEntity with the list of all books
     */
    @Operation(
            summary = "Fetch all books",
            description = "Fetches all book entities")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "successful operation")
    })
    @GetMapping
    public ResponseEntity findAllBooks() {
        return ResponseEntity.status(HttpStatus.OK).body(bookService.findAll());
    }

    /**
     * Handles the request to find a book by its id.
     *
     * @param id the id of the book to find
     * @return a ResponseEntity with the found book
     * @throws ApiExceptionResponse if the book is not found
     */
    @Operation(
            summary = "Finds book by id",
            description = "Finds the book based on the id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "book found"),
            @ApiResponse(responseCode = "404", description = "book not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity findBookById(@PathVariable Long id) throws ApiExceptionResponse {
        return ResponseEntity.status(HttpStatus.OK).body(bookService.findBookById(id));
    }

    /**
     * Handles the request to find books by their title.
     *
     * @param title the title to search for
     * @return a ResponseEntity with the list of found books
     */
    @Operation(
            summary = "Finds book by title",
            description = "Finds the book based on the title")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "book found"),
            @ApiResponse(responseCode = "404", description = "book not found")
    })
    @GetMapping("/search/title")
    public ResponseEntity<List<BookDTO>> findBooksByTitle(@RequestParam String title) {
        List<BookDTO> bookDTOs = bookService.findBooksByTitle(title);
        return new ResponseEntity<>(bookDTOs, HttpStatus.OK);
    }

    /**
     * Handles the request to save a new book.
     *
     * @param newBook the book to save
     * @return a ResponseEntity with the saved book
     */
    @Operation(
            summary = "Saves book",
            description = "Saves a new book based on the provided data")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "successful operation")
    })
    @PostMapping
    public ResponseEntity saveNewBook(@Valid @RequestBody BookCreationDTO newBook) {
        return ResponseEntity.status(HttpStatus.OK).body(bookService.saveBook(newBook));
    }

    /**
     * Handles the request to update a book.
     *
     * @param bookDto the book to update
     * @return a ResponseEntity with the updated book
     * @throws ApiExceptionResponse if the book is not found
     */
    @Operation(
            summary = "Update book",
            description = "Updates a book based on the provided data")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "successful operation")
    })
    @PutMapping
    public ResponseEntity updateBook(@RequestBody BookDTO bookDto) throws ApiExceptionResponse {
        return ResponseEntity.status(HttpStatus.OK).body(bookService.updateBook(bookDto));
    }

    /**
     * Handles the request to delete a book.
     *
     * @param id the id of the book to delete
     * @return a ResponseEntity with the status of the operation
     * @throws ApiExceptionResponse if the book is not found
     */
    @Operation(
            summary = "Delete book",
            description = "Deletes a book based on the id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "successful operation")
    })
    @DeleteMapping("/delete/{id}")
    public ResponseEntity deleteBook(@PathVariable Long id) throws ApiExceptionResponse {
        return ResponseEntity.status(HttpStatus.OK).body(bookService.deleteBook(id));
    }

    @GetMapping("/search/genre")
    public ResponseEntity<List<BookDTO>> findBooksByGenre(@RequestParam String genre) {
        List<BookDTO> bookDTOs = bookService.findBooksByGenre(genre);
        return new ResponseEntity<>(bookDTOs, HttpStatus.OK);
    }



    @GetMapping("/available")
    public ResponseEntity<List<BookDTO>> getBooksWhereStockIsGreaterThanZero() {
        List<BookDTO> bookDTOs = bookService.findBooksWhereStockIsGreaterThanZero();
        return new ResponseEntity<>(bookDTOs, HttpStatus.OK);
    }


}
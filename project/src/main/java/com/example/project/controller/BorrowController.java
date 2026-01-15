package com.example.project.controller;

import com.example.project.dto.BookDTO;
import com.example.project.dto.BorrowDetailsCreationDTO;
import com.example.project.dto.BorrowDetailsDTO;
import com.example.project.dto.UserDTO;
import com.example.project.exceptions.ApiExceptionResponse;
import com.example.project.service.BookService;
import com.example.project.service.BorrowDetailsService;
import com.example.project.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

/**
 * BorrowController handles all the HTTP requests related to borrowing and returning books.
 */
@RestController
@RequestMapping("/borrow-details")
@Tag(name = "Borrow Details", description = "Borrow Details Api")
@CrossOrigin
@Validated
public class BorrowController {
    private final BorrowDetailsService borrowDetailsService;
    private final UserService userService;
    private final BookService bookService;

    /**
     * Constructs a BorrowController with the specified BorrowDetailsService, UserService, and BookService.
     *
     * @param borrowDetailsService the BorrowDetailsService to be used by the BorrowController
     * @param userService the UserService to be used by the BorrowController
     * @param bookService the BookService to be used by the BorrowController
     */
    public BorrowController(BorrowDetailsService borrowDetailsService, UserService userService, BookService bookService) {
        this.borrowDetailsService = borrowDetailsService;
        this.userService = userService;
        this.bookService = bookService;
    }

    /**
     * Handles the request to borrow a book.
     *
     * @param request the details of the borrow request
     * @return a ResponseEntity with the details of the borrowed book
     * @throws ApiExceptionResponse if the borrow request fails
     */
    @Operation(
            summary = "Borrow a book",
            description = "Borrow a book based on the provided data")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "successful operation"),
            @ApiResponse(responseCode = "201", description = "created")
    })
    @PostMapping("/borrow-book")
    public ResponseEntity<BorrowDetailsDTO> borrowBook(@RequestBody BorrowDetailsCreationDTO request) throws ApiExceptionResponse {
        Long userId = request.getUserId();
        Long bookId = request.getBookId();
        LocalDate borrowDate = request.getBorrowDate();
        LocalDate dueDate = request.getDueDate();

        UserDTO userDto = userService.findUserById(userId);
        BookDTO bookDto = bookService.findBookById(bookId);
        BorrowDetailsDTO borrowDetailsDTO = borrowDetailsService.borrowBook(userDto, bookDto, borrowDate, dueDate);

        return new ResponseEntity<>(borrowDetailsDTO, HttpStatus.CREATED);
    }


    /**
     * Handles the request to borrow a book.
     *
     * @param borrowDetailsId the id of the borrow details
     * @return a ResponseEntity with the details of the borrowed book
     * @throws ApiExceptionResponse if the borrow request fails
     */
    @Operation(
            summary = "Return a book",
            description = "Return a book based on the provided data")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "successful operation")
    })
    @PostMapping("/return-book")
    public ResponseEntity<BorrowDetailsCreationDTO> returnBook(@RequestParam Long borrowDetailsId, @RequestParam LocalDate returnDate) throws ApiExceptionResponse {
        BorrowDetailsCreationDTO borrowDetailsCreationDTO = borrowDetailsService.returnBook(borrowDetailsId, returnDate);
        return new ResponseEntity<>(borrowDetailsCreationDTO, HttpStatus.OK);
    }

    /**
     * Handles the request to fetch all borrow details.
     *
     * @return a ResponseEntity with the list of all borrow details
     */
    @Operation(
            summary = "Fetch all borrows",
            description = "Fetches all borrow entities")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "successful operation")
    })
    @GetMapping("/all")
    public ResponseEntity findAllBorrows() {
        return ResponseEntity.status(HttpStatus.OK).body(borrowDetailsService.findAll());
    }

    /**
     * Handles the request to delete a borrow details entry.
     *
     * @param id the id of the borrow details entry to delete
     * @return a ResponseEntity with the status of the operation
     * @throws ApiExceptionResponse if the delete request fails
     */
    @Operation(
            summary = "Delete borrow details",
            description = "Deletes a borrow details entry based on the id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "successful operation")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity deleteBorrowDetails(@Parameter(required = true, description = "Borrow details id") @PathVariable Long id) throws ApiExceptionResponse {
        return ResponseEntity.status(HttpStatus.OK).body(borrowDetailsService.deleteBorrowDetails(id));
    }

    /**
     * Handles the request to fetch all borrow details for a specific user.
     *
     * @param userId the id of the user
     * @return a ResponseEntity with the list of borrow details for the user
     */
    @Operation(
            summary = "Fetch borrow details by user id",
            description = "Fetches all borrow details for a specific user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "successful operation")
    })
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<BorrowDetailsDTO>> findBorrowsByUserId(@PathVariable Long userId) {
        List<BorrowDetailsDTO> borrowDetailsDTOs = borrowDetailsService.findBorrowsByUserId(userId);
        return new ResponseEntity<>(borrowDetailsDTOs, HttpStatus.OK);
    }

    @GetMapping("/export/{userId}")
    public ResponseEntity<String> exportBorrowDetailsEntries(@PathVariable Long userId, @RequestParam String fileType) {
        String content = borrowDetailsService.exportLastBorrowDetailsEntry(userId, fileType);
        return new ResponseEntity<>(content, HttpStatus.OK);
    }
}
package com.example.project.service.implementation;

import com.example.project.constants.FileType;
import com.example.project.constants.NotificationEndpoints;
import com.example.project.dto.BookDTO;
import com.example.project.dto.BorrowDetailsCreationDTO;
import com.example.project.dto.BorrowDetailsDTO;
import com.example.project.dto.UserDTO;
import com.example.project.exceptions.ApiExceptionResponse;
import com.example.project.exporter.FileExporter;
import com.example.project.exporter.TXTFileExporter;
import com.example.project.exporter.XMLFileExporter;
import com.example.project.mapper.BookMapper;
import com.example.project.mapper.BorrowDetailsMapper;
import com.example.project.mapper.UserMapper;
import com.example.project.model.Book;
import com.example.project.model.BorrowDetails;
import com.example.project.repository.BookRepository;
import com.example.project.repository.BorrowDetailsRepository;
import com.example.project.repository.UserRepository;
import com.example.project.service.BookService;
import com.example.project.service.BorrowDetailsService;
import org.springframework.http.HttpStatus;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * BorrowDetailsServiceImplementation provides the concrete implementation of the BorrowDetailsService interface.
 */
@Service
@Transactional
public class BorrowDetailsServiceImplementation implements BorrowDetailsService {

    private final BorrowDetailsRepository borrowDetailsRepository;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final BookService bookService;
    private final SimpMessagingTemplate template;

    /**
     * Constructs a BorrowDetailsServiceImplementation with the specified BorrowDetailsRepository, UserRepository, BookRepository, and BookService.
     *
     * @param borrowDetailsRepository the BorrowDetailsRepository to be used by the BorrowDetailsServiceImplementation
     * @param userRepository          the UserRepository to be used by the BorrowDetailsServiceImplementation
     * @param bookRepository          the BookRepository to be used by the BorrowDetailsServiceImplementation
     * @param bookService             the BookService to be used by the BorrowDetailsServiceImplementation
     * @param template
     */
    public BorrowDetailsServiceImplementation(BorrowDetailsRepository borrowDetailsRepository,
                                              UserRepository userRepository,
                                              BookRepository bookRepository,
                                              BookService bookService, SimpMessagingTemplate template) {
        this.borrowDetailsRepository = borrowDetailsRepository;
        this.userRepository = userRepository;
        this.bookRepository = bookRepository;
        this.bookService = bookService;
        this.template = template;
    }

    /**
     * Fetches all borrow details.
     *
     * @return a list of all borrow details
     */
    @Override
    public List<BorrowDetailsDTO> findAll() {
        return ((List<BorrowDetails>)borrowDetailsRepository.findAll()).stream()
                .map(BorrowDetailsMapper::toDto)
                .collect(Collectors.toList());
    }

    /**
     * Finds a borrow detail by their id.
     *
     * @param id the id of the borrow detail to find
     * @return the found borrow detail
     */
    @Override
    public BorrowDetailsDTO findBorrowDetailsById(Long id) {
        BorrowDetails borrowDetails = borrowDetailsRepository.findById(id).orElseThrow();
        return BorrowDetailsMapper.toDto(borrowDetails);
    }

    /**
     * Saves a borrow detail.
     *
     * @param borrowDetailsDto the borrow detail to save
     * @return the saved borrow detail
     */
    @Override
    public BorrowDetailsDTO saveBorrowDetails(BorrowDetailsDTO borrowDetailsDto) {
        BorrowDetails borrowDetails = BorrowDetailsMapper.toEntity(borrowDetailsDto);
        BorrowDetails savedBorrowDetails = borrowDetailsRepository.save(borrowDetails);
        return BorrowDetailsMapper.toDto(savedBorrowDetails);
    }

    /**
     * Updates a borrow detail and checks for existence of new values.
     *
     * @param borrowDetailsDto the borrow detail to update
     * @return the updated borrow detail
     */
    @Override
    public BorrowDetailsDTO updateBorrowDetails(BorrowDetailsDTO borrowDetailsDto) {
        boolean exists = borrowDetailsRepository.findById(borrowDetailsDto.getId()).isPresent();
        if(exists) {
            BorrowDetails borrowDetailsToBeUpdated = borrowDetailsRepository.findById(borrowDetailsDto.getId()).get();
            if(borrowDetailsDto.getBorrowDate() != null) {
                borrowDetailsToBeUpdated.setBorrowDate(borrowDetailsDto.getBorrowDate());
            }
            BorrowDetails updatedBorrowDetails = borrowDetailsRepository.save(borrowDetailsToBeUpdated);
            return BorrowDetailsMapper.toDto(updatedBorrowDetails);
        }
        return null;
    }

    /**
     * Deletes a borrow detail.
     *
     * @param id the id of the borrow detail to delete
     * @return true if the borrow detail was deleted, false otherwise
     */
    @Override
    public boolean deleteBorrowDetails(Long id) {
        boolean exists = borrowDetailsRepository.findById(id).isPresent();
        if(exists) {
            borrowDetailsRepository.deleteById(id);
            return true;
        }
        return false;
    }

    /**
     * Adds a book and user to a borrow detail.
     *
     * @param borrowDetailsId the id of the borrow detail
     * @param userId the id of the user
     * @param bookId the id of the book
     * @return the updated borrow detail
     */
    @Override
    public BorrowDetailsDTO addBookAndUserToBorrowDetails(Long borrowDetailsId, Long userId, Long bookId) {
        BorrowDetails borrowDetails = borrowDetailsRepository.findById(borrowDetailsId).orElseThrow();
        borrowDetails.setUser(userRepository.findById(userId).orElseThrow());
        borrowDetails.setBook(bookRepository.findById(bookId).orElseThrow());
        BorrowDetails updatedBorrowDetails = borrowDetailsRepository.save(borrowDetails);
        return BorrowDetailsMapper.toDto(updatedBorrowDetails);
    }

    /**
     * Borrows a book.
     *
     * @param userDto the user borrowing the book
     * @param bookDto the book to borrow
     * @param borrowDate the date the book is borrowed
     * @param dueDate the date the book is due
     * @return the borrow details
     * @throws ApiExceptionResponse if the borrow request fails
     */
    @Override
    public BorrowDetailsDTO borrowBook(UserDTO userDto, BookDTO bookDto, LocalDate borrowDate, LocalDate dueDate) throws ApiExceptionResponse {
        BookDTO bookDtoFromDb = bookService.findBookById(bookDto.getId());
        if (bookDtoFromDb.getStock() <= 0) {

            throw ApiExceptionResponse.builder()
                    .errors(Collections.singletonList(bookDtoFromDb.getTitle() + " is out of stock"))
                    .message(bookDtoFromDb.getTitle() + " is out of stock")
                    .status(HttpStatus.NOT_FOUND)
                    .build();
        }

        if (dueDate != null && dueDate.isBefore(borrowDate)) {
            throw ApiExceptionResponse.builder()
                    .errors(Collections.singletonList("Due date cannot be before borrow date"))
                    .message("Due date cannot be before borrow date")
                    .status(HttpStatus.BAD_REQUEST)
                    .build();
        }

        bookDtoFromDb.setStock(bookDtoFromDb.getStock() - 1);
        bookService.updateBook(bookDtoFromDb);

        BorrowDetails borrowDetails = new BorrowDetails();
        borrowDetails.setUser(UserMapper.toEntity(userDto));
        borrowDetails.setBook(BookMapper.toEntity(bookDtoFromDb));
        borrowDetails.setBorrowDate(borrowDate);
        borrowDetails.setDueDate(dueDate);

        BorrowDetails savedBorrowDetails = borrowDetailsRepository.save(borrowDetails);

        String notification = "Borrowed " + bookDto.getTitle() + " by " + userDto.getName();
        template.convertAndSend(NotificationEndpoints.BORROW_BOOK_NOTIFICATION + "/" + userDto.getId(), notification);

        return BorrowDetailsMapper.toDto(savedBorrowDetails);
    }

    /**
     * Returns a book.
     *
     * @param borrowDetailsId the id of the corresponding borrow details
     * @param returnDate the date the book is returned
     * @return the borrow details
     * @throws ApiExceptionResponse if the return request fails
     */
    @Override
    public BorrowDetailsCreationDTO returnBook(Long borrowDetailsId, LocalDate returnDate) throws ApiExceptionResponse {
        BorrowDetails borrowDetails = borrowDetailsRepository.findById(borrowDetailsId).orElseThrow();

        if (borrowDetails.getReturnDate() != null) {
            throw ApiExceptionResponse.builder()
                    .errors(Collections.singletonList("Book has already been returned"))
                    .message("Book has already been returned")
                    .status(HttpStatus.BAD_REQUEST)
                    .build();
        }

        if (returnDate.isBefore(borrowDetails.getBorrowDate())){
            throw ApiExceptionResponse.builder()
                    .errors(Collections.singletonList("Return date cannot be before borrow date"))
                    .message("Return date cannot be before borrow date")
                    .status(HttpStatus.BAD_REQUEST)
                    .build();
        }

        borrowDetails.setReturnDate(returnDate);

        if (returnDate.isAfter(borrowDetails.getDueDate())) {
            long daysLate = ChronoUnit.DAYS.between(borrowDetails.getDueDate(), returnDate);
            borrowDetails.setLateReturnFee((int) daysLate * 10);
        } else {
            borrowDetails.setLateReturnFee(0);
        }

        Book book = bookRepository.findById(borrowDetails.getBook().getId()).orElseThrow();

        book.setStock(book.getStock() + 1);

        bookRepository.save(book);
        BorrowDetails updatedBorrowDetails = borrowDetailsRepository.save(borrowDetails);

        return BorrowDetailsMapper.toCreationDto(updatedBorrowDetails);
    }

    /**
     * Finds borrow details for a user, given their id.
     *
     * @param userId the id of the user
     * @return a list of borrow details
     */
    @Override
    public List<BorrowDetailsDTO> findBorrowsByUserId(Long userId) {
        List<BorrowDetails> borrowDetails = borrowDetailsRepository.findByUserId(userId);
        return borrowDetails.stream()
                .map(BorrowDetailsMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public String exportLastBorrowDetailsEntry(Long userId, String fileType) {
        List<BorrowDetailsDTO> borrowDetailsDTOs = findBorrowsByUserId(userId);
        BorrowDetailsDTO lastBorrowDetailsDTO = borrowDetailsDTOs.get(borrowDetailsDTOs.size() - 1);
        FileExporter fileExporter;
        if (fileType.equals(FileType.XML)) {
            fileExporter = new XMLFileExporter();
            return fileExporter.exportData(lastBorrowDetailsDTO);
        } else if (fileType.equals(FileType.TXT)) {
            fileExporter = new TXTFileExporter();
            return fileExporter.exportData(lastBorrowDetailsDTO);
        }
        return null;
    }

}
package com.example.project.service;

import com.example.project.dto.BookDTO;
import com.example.project.dto.BorrowDetailsCreationDTO;
import com.example.project.dto.BorrowDetailsDTO;
import com.example.project.dto.UserDTO;
import com.example.project.exceptions.ApiExceptionResponse;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public interface BorrowDetailsService {
    List<BorrowDetailsDTO> findAll();
    BorrowDetailsDTO findBorrowDetailsById(Long id);
    BorrowDetailsDTO saveBorrowDetails(BorrowDetailsDTO borrowDetailsDto);
    BorrowDetailsDTO updateBorrowDetails(BorrowDetailsDTO borrowDetailsDto);
    boolean deleteBorrowDetails(Long id);

    BorrowDetailsDTO addBookAndUserToBorrowDetails(Long borrowDetailsId, Long userId, Long bookId);
    BorrowDetailsDTO borrowBook(UserDTO userDto, BookDTO bookDto, LocalDate borrowDate, LocalDate dueDate) throws ApiExceptionResponse;
    BorrowDetailsCreationDTO returnBook(Long borrowDetailsId, LocalDate returnDate) throws ApiExceptionResponse;
    List<BorrowDetailsDTO> findBorrowsByUserId(Long userId);

    String exportLastBorrowDetailsEntry(Long userId, String fileType);
}
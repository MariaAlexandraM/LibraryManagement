package com.example.project.mapper;

import com.example.project.dto.BorrowDetailsCreationDTO;
import com.example.project.dto.BorrowDetailsDTO;
import com.example.project.model.BorrowDetails;
import com.example.project.model.Book;
import com.example.project.model.User;
import com.example.project.repository.BookRepository;
import com.example.project.repository.UserRepository;

public class BorrowDetailsMapper {

    private static UserRepository userRepository;
    private static BookRepository bookRepository;

    public BorrowDetailsMapper(UserRepository userRepository, BookRepository bookRepository) {
        BorrowDetailsMapper.userRepository = userRepository;
        BorrowDetailsMapper.bookRepository = bookRepository;
    }

    public static BorrowDetails toEntity(BorrowDetailsDTO dto) {
        User user = userRepository.findById(dto.getUserId()).orElse(null);
        Book book = bookRepository.findById(dto.getBookId()).orElse(null);

        return BorrowDetails.builder()
                .id(dto.getId())
                .user(user)
                .book(book)
                .borrowDate(dto.getBorrowDate())
                .dueDate(dto.getDueDate())
                .returnDate(dto.getReturnDate())
                .lateReturnFee(dto.getLateReturnFee())
                .build();
    }

    public static BorrowDetailsDTO toDto(BorrowDetails borrowDetails) {

        return BorrowDetailsDTO.builder()
                .id(borrowDetails.getId())
                .userId(borrowDetails.getUser().getId())
                .bookId(borrowDetails.getBook().getId())
                .bookTitle(borrowDetails.getBook().getTitle())
                .borrowDate(borrowDetails.getBorrowDate())
                .dueDate(borrowDetails.getDueDate())
                .returnDate(borrowDetails.getReturnDate())
                .lateReturnFee(borrowDetails.getLateReturnFee())
                .build();
    }

    public static BorrowDetailsCreationDTO toCreationDto(BorrowDetails borrowDetails) {
        return BorrowDetailsCreationDTO.builder()
                .userId(borrowDetails.getUser().getId())
                .bookId(borrowDetails.getBook().getId())
                .bookTitle(borrowDetails.getBook().getTitle())
                .borrowDate(borrowDetails.getBorrowDate())
                .dueDate(borrowDetails.getDueDate())
                .returnDate(borrowDetails.getReturnDate())
                .lateReturnFee(borrowDetails.getLateReturnFee())
                .build();
    }
}
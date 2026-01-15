package com.example.project.mapper;

import com.example.project.dto.BookCreationDTO;
import com.example.project.dto.BookDTO;
import com.example.project.model.Book;

public class BookMapper {
    public static Book toEntity(BookDTO dto) {
        return Book.builder()
                .title(dto.getTitle())
                .stock(dto.getStock())
                .genre(dto.getGenre())
                .id(dto.getId())
                .build();
    }

    public static BookDTO toDto(Book book) {
        return BookDTO.builder()
                .title(book.getTitle())
                .stock(book.getStock())
                .genre(book.getGenre())
                .id(book.getId())
                .build();
    }

    public static Book toCreationEntity(BookCreationDTO dto) {
        return Book.builder()
                .title(dto.getTitle())
                .stock(dto.getStock())
                .genre(dto.getGenre())
                .build();
    }
}

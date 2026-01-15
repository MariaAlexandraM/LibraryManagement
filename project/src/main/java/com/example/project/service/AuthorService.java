package com.example.project.service;

import com.example.project.dto.AuthorDTO;
import com.example.project.dto.BookDTO;
import com.example.project.exceptions.ApiExceptionResponse;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public interface AuthorService {
    List<AuthorDTO> findAll();
    AuthorDTO findAuthorById(Long id);
    AuthorDTO saveAuthor(AuthorDTO authorDto);
    AuthorDTO updateAuthor(AuthorDTO authorDto);
    boolean deleteAuthor(Long id);
    AuthorDTO addBookToAuthor(Long authorId, BookDTO bookDto);
    AuthorDTO findAuthorByName(String name) throws ApiExceptionResponse;
}
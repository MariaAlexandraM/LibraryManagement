package com.example.project.service.implementation;

import com.example.project.dto.AuthorDTO;
import com.example.project.dto.BookDTO;
import com.example.project.exceptions.ApiExceptionResponse;
import com.example.project.mapper.AuthorMapper;
import com.example.project.mapper.BookMapper;
import com.example.project.model.Author;
import com.example.project.model.Book;
import com.example.project.repository.AuthorRepository;
import com.example.project.service.AuthorService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * AuthorServiceImplementation provides the concrete implementation of the AuthorService interface.
 */
@Service
@Transactional
public class AuthorServiceImplementation implements AuthorService {

    private final AuthorRepository authorRepository;

    /**
     * Constructs an AuthorServiceImplementation with the specified AuthorRepository.
     *
     * @param authorRepository the AuthorRepository to be used by the AuthorServiceImplementation
     */
    public AuthorServiceImplementation(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    /**
     * Fetches all authors.
     *
     * @return a list of all authors
     */
    @Override
    public List<AuthorDTO> findAll() {
        return ((List<Author>)authorRepository.findAll()).stream()
                .map(AuthorMapper::toDto)
                .collect(Collectors.toList());
    }

    /**
     * Finds an author by their id.
     *
     * @param id the id of the author to find
     * @return the found author
     */
    @Override
    public AuthorDTO findAuthorById(Long id) {
        Author author = authorRepository.findById(id).orElseThrow();
        return AuthorMapper.toDto(author);
    }

    /**
     * Saves an author.
     *
     * @param authorDto the author to save
     * @return the saved author
     */
    @Override
    public AuthorDTO saveAuthor(AuthorDTO authorDto) {
        Author author = AuthorMapper.toEntity(authorDto);
        Author savedAuthor = authorRepository.save(author);
        return AuthorMapper.toDto(savedAuthor);
    }

    /**
     * Updates an author and checks for existence of new values.
     *
     * @param authorDto the author to update
     * @return the updated author
     */
    @Override
    public AuthorDTO updateAuthor(AuthorDTO authorDto) {
        boolean exists = authorRepository.findById(authorDto.getId()).isPresent();
        if(exists) {
            Author authorToBeUpdated = authorRepository.findById(authorDto.getId()).get();
            if(authorDto.getName() != null) {
                authorToBeUpdated.setName(authorDto.getName());
            }
            Author updatedAuthor = authorRepository.save(authorToBeUpdated);
            return AuthorMapper.toDto(updatedAuthor);
        }
        return null;
    }

    /**
     * Deletes an author.
     *
     * @param id the id of the author to delete
     * @return true if the author was deleted, false otherwise
     */
    @Override
    public boolean deleteAuthor(Long id) {
        boolean exists = authorRepository.findById(id).isPresent();
        if(exists) {
            authorRepository.deleteById(id);
            return true;
        }
        return false;
    }


    /**
     * Adds a book to an author.
     *
     * @param authorId the id of the author
     * @param bookDto the book to add
     * @return the updated author
     */
    @Override
    public AuthorDTO addBookToAuthor(Long authorId, BookDTO bookDto) {
        Author author = authorRepository.findById(authorId).orElseThrow();
        Book book = BookMapper.toEntity(bookDto);
        author.getBooks().add(book);
        Author updatedAuthor = authorRepository.save(author);
        return AuthorMapper.toDto(updatedAuthor);
    }


    /**
     * Finds an author by their name.
     *
     * @param name the name of the author to find
     * @return the found author
     * @throws ApiExceptionResponse if the author is not found
     */
    @Override
    public AuthorDTO findAuthorByName(String name) throws ApiExceptionResponse {
        Author author = authorRepository.findAuthorByName(name);
        if(author == null) {
            throw ApiExceptionResponse.builder()
                    .errors(Collections.singletonList("No author with name " + name))
                    .message("No author with name " + name)
                    .status(HttpStatus.NOT_FOUND)
                    .build();
        }
        return AuthorMapper.toDto(author);
    }

}
package com.example.project.serviceImplementations;

import com.example.project.dto.AuthorDTO;
import com.example.project.exceptions.ApiExceptionResponse;
import com.example.project.model.Author;
import com.example.project.model.Book;
import com.example.project.repository.AuthorRepository;
import com.example.project.service.implementation.AuthorServiceImplementation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.MockitoAnnotations.initMocks;

public class AuthorServiceImplementationTest {
    // UUT
   /* private AuthorServiceImplementation authorService;

    @Mock
    private AuthorRepository authorRepository;

    @BeforeEach
    void setUp() {
        initMocks(this);
        authorService = new AuthorServiceImplementation(authorRepository);
    }


    @Test // READ
    public void givenExistingAuthor_whenFindAuthorByName_thenReturnAuthor() throws ApiExceptionResponse {
        // given
        String NAME = "TestAuthor";
        Author author = new Author();
        author.setId(1L);
        author.setName(NAME);
        when(authorRepository.findAuthorByName(NAME)).thenReturn(author);

        // when
        AuthorDTO resultAuthor = authorService.findAuthorByName(NAME);

        // then
        assertNotNull(resultAuthor);
        assertEquals(NAME, resultAuthor.getName());

        verify(authorRepository, times(1)).findAuthorByName(NAME);
        verify(authorRepository, times(0)).findAll();
    }

    @Test // READ
    public void givenExistingAuthor_whenFindAuthorById_thenReturnAuthor() {
        // given
        String NAME = "TestAuthor";
        Author author = new Author();
        author.setId(1L);
        author.setName(NAME);
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));

        // when
        AuthorDTO resultAuthor = authorService.findAuthorById(1L);

        // then
        assertNotNull(resultAuthor);
        assertEquals(NAME, resultAuthor.getName());

        verify(authorRepository, times(1)).findById(1L);
        verify(authorRepository, times(0)).findAll();
    }

    @Test // READ
    public void givenNonExistingAuthor_whenFindAuthorById_thenThrowException() {
        assertThrows(NoSuchElementException.class, () -> {
            authorService.findAuthorById(1L);
        });
    }

   /@Test // CREATE
    public void givenValidAuthor_whenSaveAuthor_thenAuthorIsSaved() {
        // given
        String NAME = "TestAuthor";
        Author author = new Author();
        author.setId(1L);
        author.setName(NAME);
        when(authorRepository.save(author)).thenReturn(author);

        // when
        Author resultAuthor = authorService.saveAuthor(author);

        // then
        assertNotNull(resultAuthor);
        assertEquals(NAME, resultAuthor.getName());

        verify(authorRepository, times(1)).save(author);
    }

    @Test // DELETE
    public void givenValidAuthor_whenSaveAuthor_thenAuthorIsDeleted() {
        // given
        String NAME = "TestAuthor";
        Author author = new Author();
        author.setId(1L);
        author.setName(NAME);
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));

        // when
        boolean isDeleted = authorService.deleteAuthor(1L);

        // then
        assertTrue(isDeleted);
        verify(authorRepository, times(1)).findById(1L);
        verify(authorRepository, times(1)).deleteById(1L);
    }

    @Test // ADD_BOOK_TO_AUTHOR
    public void givenValidAuthorAndBook_whenAddBookToAuthor_thenBookIsAddedToAuthor() {
        // given
        String NAME = "TestAuthor";
        Author author = new Author();
        author.setId(1L);
        author.setName(NAME);

        Book book = new Book(1L, "TestBook", 1, "TestGenre");


        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(authorRepository.save(author)).thenReturn(author);

        // when
        Author updatedAuthor = authorService.addBookToAuthor(1L, book);

        // then
        assertNotNull(updatedAuthor);
        assertEquals(NAME, updatedAuthor.getName());
        assertTrue(updatedAuthor.getBooks().contains(book));

        verify(authorRepository, times(1)).findById(1L);
        verify(authorRepository, times(1)).save(author);
    }
*/

}

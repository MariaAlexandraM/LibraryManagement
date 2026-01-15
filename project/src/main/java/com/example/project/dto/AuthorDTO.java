package com.example.project.dto;

import com.example.project.model.Book;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class AuthorDTO {
    private Long id;

    @NotNull
    @Size(min = 3, max = 50, message = "Size must be between {min} and {max}")
    private String name;

    private List<BookDTO> books;
}

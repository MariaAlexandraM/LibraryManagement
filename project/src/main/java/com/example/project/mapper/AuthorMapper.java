package com.example.project.mapper;

import com.example.project.dto.AuthorCreationDTO;
import com.example.project.dto.AuthorDTO;
import com.example.project.model.Author;

import java.util.stream.Collectors;

public class AuthorMapper {

    public static Author toEntity(AuthorDTO dto) {
        return Author.builder()
                .name(dto.getName())
                .id(dto.getId())
                .build();
    }

    public static AuthorDTO toDto(Author author) {
        return AuthorDTO.builder()
                .name(author.getName())
                .id(author.getId())
                .books(author.getBooks().stream()
                        .map(BookMapper::toDto)
                        .collect(Collectors.toList()))
                .build();
    }

    public static Author toCreationEntity(AuthorCreationDTO dto) {
        return Author.builder()
                .name(dto.getName())
                .build();
    }

}

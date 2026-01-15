package com.example.project.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class BookCreationDTO {
    @NotNull
    @Size(min = 3, max = 50, message = "Size must be between {min} and {max}")
    private String title;

    //@Min(0) // message = "Stock must be greater than zero")
    private int stock;

    @NotNull
    @Size(min = 3, max = 50, message = "Size must be between {min} and {max}")
    private String genre;
}

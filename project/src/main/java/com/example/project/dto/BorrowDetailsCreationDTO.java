package com.example.project.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Builder
public class BorrowDetailsCreationDTO {

    @NotNull
    private Long userId;

    @NotNull
    private Long bookId;

    @NotNull
    private String bookTitle;

    @NotNull
    private LocalDate borrowDate;

    @NotNull
    private LocalDate dueDate;

    private LocalDate returnDate;

    private int lateReturnFee;
}
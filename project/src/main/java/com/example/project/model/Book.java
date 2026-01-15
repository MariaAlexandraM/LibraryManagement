package com.example.project.model;

import com.example.project.constants.Genre;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
@Entity
@Table(name = "book")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Size(min = 3, max = 50, message = "Size must be between {min} and {max}")
    @Column(name = "title")
    private String title;

    //@Min(0) // message = "Stock must be greater than zero")
    @Column(name = "stock")
    private int stock;

    @NotNull
    @Column(name = "genre")
    @Size(min = 3, max = 50, message = "Size must be between {min} and {max}")
    private String genre;
}

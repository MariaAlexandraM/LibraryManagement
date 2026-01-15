package com.example.project.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@XmlRootElement(name = "borrowDetails")
@XmlAccessorType(XmlAccessType.FIELD)
public class BorrowDetailsDTO {
    private Long id;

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

    @Override
    public String toString() {
        return "BorrowDetailsDTO{\n" +
                "\tid=" + id + ",\n" +
                "\tuserId=" + userId + ",\n" +
                "\tbookId=" + bookId + ",\n" +
                "\tbookTitle='" + bookTitle + "',\n" +
                "\tborrowDate=" + borrowDate + ",\n" +
                "\tdueDate=" + dueDate + ",\n" +
                "\treturnDate=" + returnDate + ",\n" +
                "\tlateReturnFee=" + lateReturnFee + "\n" +
                '}';
    }
}

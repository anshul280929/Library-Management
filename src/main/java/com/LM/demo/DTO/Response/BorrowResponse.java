package com.LM.demo.DTO.Response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class BorrowResponse {
    private Long borrowId;

    private String bookTitle;

    private String isbn;

    private String userName;

    private LocalDate borrowDate;

    private LocalDate dueDate;

    private String status;
}

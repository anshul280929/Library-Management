package com.LM.demo.DTO.Response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BookResponse {
    private Long id;

    private String isbn;

    private String title;

    private String publisher;

    private Integer publishedYear;

    private Integer totalCopies;

    private Integer availableCopies;

    private String shelfLocation;

    private CategoryResponse category;

    private List<AuthorResponse> authors;
}

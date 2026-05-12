package com.LM.demo.DTO.Request;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.util.List;


@Data
public class UpdateBookRequest {
    @NotBlank
    private String title;

    @NotNull
    @Positive
    private Integer totalCopies;

    @NotBlank
    private String publisher;

    @NotNull
    private Integer publishedYear;

    @NotNull
    private Long categoryId;

    @NotEmpty
    private List<Long> authorIds;

    private String shelfLocation;
}

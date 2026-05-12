package com.LM.demo.DTO.Request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BorrowBookRequest {
    @NotNull
    private Long userId;

    @NotNull
    private Long bookId;

}

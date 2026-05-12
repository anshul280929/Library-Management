package com.LM.demo.DTO.Request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginReuqest {

    @NotBlank
    @Email
    private String Email;
    @NotBlank
    private String Password;
}

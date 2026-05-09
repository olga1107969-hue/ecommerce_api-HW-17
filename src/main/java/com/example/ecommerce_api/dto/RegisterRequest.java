package com.example.ecommerce_api.dto;

import com.example.ecommerce_api.validation.ValidURL;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RegisterRequest {
    @NotBlank(message = "Username обязательно")
    private String username;

    @NotBlank(message = "Email обязательно")
    @Email(message = "Неверный формат почты")
    private String email;

    @NotBlank(message = "Пароль обязательно")
    private String password;

    @ValidURL(message = "Неверный формат ссылки")
    private String website;
}
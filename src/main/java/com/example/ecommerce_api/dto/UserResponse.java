package com.example.ecommerce_api.dto;

import lombok.Data;

@Data
public class UserResponse {
    private Long id;
    private String username;
    private String email;
    private String website;

    // Статический метод для удобства (если препод его использовал)
    public static UserResponse from(Object any) {
        return new UserResponse();
    }
}
package com.example.ecommerce_api.service;

import com.example.ecommerce_api.dto.RegisterRequest;
import com.example.ecommerce_api.dto.UserResponse;
import com.example.ecommerce_api.handler.BusinessException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
@RequiredArgsConstructor
public class UserService {

    public UserResponse register(RegisterRequest request) {
        // Задание 3: Имитация проверки (бизнес-исключение)
        if ("error@test.com".equals(request.getEmail())) {
            throw new BusinessException("User with this email already exists");
        }

        // Задание 4: Возвращаем DTO
        UserResponse response = new UserResponse();
        response.setId(new Random().nextLong(1000));
        response.setUsername(request.getUsername());
        response.setEmail(request.getEmail());
        response.setWebsite(request.getWebsite());

        return response;
    }
}

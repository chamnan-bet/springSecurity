package com.example.IMS.controller.api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.IMS.dto.UserDto;


@RestController
@RequestMapping("/api")
public class ApiController {
    

    @GetMapping("/")
    public ResponseEntity<ApiResponse<String>> index() {
        return ResponseEntity.ok(
            new ApiResponse<>(
                true,
                "Request successful",
                "Hello to the Beautiful World!!"
            )
        );
    }

    @GetMapping("/admins")
    public String admin() {
        return "Admin access granted";
    }

    @GetMapping("/user")
    public ApiResponse<UserDto> user() {
        return new ApiResponse<>(
            true,
            "User loaded",
            new UserDto(1L, "black")
        );
    }
}
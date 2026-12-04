package org.example.springeducationproj.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateUserRequest(

        @NotBlank
        @Size(max = 100)
        String name,

        @Size(max = 100)
        @Email
        @NotBlank
        String email
)
{}

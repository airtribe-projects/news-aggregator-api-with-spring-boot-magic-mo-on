package com.example.newsapp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.List;

public class AuthDtos {

    public record RegisterRequest(@NotBlank String username, @NotBlank @Size(min = 6) String password) {}

    public record LoginRequest(@NotBlank String username, @NotBlank String password) {}

    public record LoginResponse(String token) {}

    public record PreferencesRequest(List<String> categories) {}

    public record PreferencesResponse(List<String> categories) {}
}

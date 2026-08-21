package com.employee.management.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LogInDto {
    private String username;
    private String email;
    @NotBlank
    private String password;
}

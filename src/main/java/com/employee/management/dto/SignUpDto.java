package com.employee.management.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SignUpDto {
    @NotNull
    private String username;
    private String fullName;
    @Email
    private String email;
    @NotBlank
    private String password;
    @NotNull
    private long deptId;
}

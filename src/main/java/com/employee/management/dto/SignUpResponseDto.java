package com.employee.management.dto;

import lombok.Data;

@Data
public class SignUpResponseDto {
    private String accessToken;
    private Long userId;
    private String username;
    private String email;
    private String fullName;
    private String deptName;
}

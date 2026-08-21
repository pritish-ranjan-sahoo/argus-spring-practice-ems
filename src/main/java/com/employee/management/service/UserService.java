package com.employee.management.service;

import com.employee.management.dto.LogInDto;
import com.employee.management.dto.LoginResponseDto;
import com.employee.management.dto.SignUpDto;
import com.employee.management.dto.SignUpResponseDto;

public interface UserService {
    public SignUpResponseDto createNewUser(SignUpDto newUser);
    public LoginResponseDto getUser(LogInDto user);
}

package com.employee.management.controllers;


import com.employee.management.dto.LogInDto;
import com.employee.management.dto.LoginResponseDto;
import com.employee.management.dto.SignUpDto;
import com.employee.management.dto.SignUpResponseDto;
import com.employee.management.service.NotificationService;
import com.employee.management.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
@RequiredArgsConstructor
@Slf4j
public class PublicController {

    private final UserService userService;
    private final NotificationService notificationService;

    @GetMapping("/health-check")
    public ResponseEntity<String> healthCheck(){
        return ResponseEntity.ok("The app is running fine!!!");
    }

    @GetMapping("/send-mail")
    public ResponseEntity<String> sendNotification(){
        notificationService.sendEmail("pritishpratyush8338@gmail.com","Testing send mail","Mail body");
        return ResponseEntity.ok("Notification Sent!!!");
    }

    @PostMapping("/sign-up")
    public ResponseEntity<SignUpResponseDto> signUp(@RequestBody @Valid SignUpDto newUser){
        SignUpResponseDto createdUser = userService.createNewUser(newUser);
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> logIn(@RequestBody @Valid LogInDto user){
        LoginResponseDto foundUser = userService.getUser(user);
        return ResponseEntity.ok(foundUser);
    }

}

package com.employee.management.error;

import lombok.Data;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import java.time.LocalDateTime;

@Data
public class ErrorLog {
    private LocalDateTime errorTimeStamp = LocalDateTime.now();
    private final String error;
    private final HttpStatus statusCode;
}

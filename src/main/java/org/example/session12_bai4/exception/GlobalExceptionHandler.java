package org.example.session12_bai4.exception;


import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    // Xử lý StudentNotFoundException
    @ExceptionHandler(StudentNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, Object> handleStudentNotFound(
            StudentNotFoundException ex
    ) {

        Map<String, Object> response = new HashMap<>();

        response.put("error", ex.getMessage());
        response.put("status", 404);

        return response;
    }

    // Xử lý lỗi chung
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Map<String, Object> handleException(Exception ex) {

        log.error("Lỗi hệ thống: {}", ex.getMessage());

        Map<String, Object> response = new HashMap<>();

        response.put("error", ex.getMessage());
        response.put("status", 500);

        return response;
    }
}

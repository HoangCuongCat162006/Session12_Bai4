package org.example.session12_bai4.exception;

// Exception khi không tìm thấy student
public class StudentNotFoundException extends RuntimeException {

    public StudentNotFoundException(String message) {
        super(message);
    }
}

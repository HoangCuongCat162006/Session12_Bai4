package org.example.session12_bai4.controller;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.session12_bai4.entity.Student;
import org.example.session12_bai4.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
@Slf4j
public class StudentController {

    private final StudentService studentService;

    // API lấy danh sách student
    @GetMapping
    public List<Student> getAllStudents() {

        log.info("Request GET /api/students");

        return studentService.getAllStudents();
    }

    // API lấy student theo id
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {

        log.info("Request GET /api/students/{}", id);

        return studentService.getStudentById(id);
    }

    // API thêm student
    @PostMapping
    public Student createStudent(@RequestBody Student student) {

        log.info("Request POST /api/students");

        return studentService.createStudent(student);
    }

    // API cập nhật student
    @PutMapping("/{id}")
    public Student updateStudent(
            @PathVariable Long id,
            @RequestBody Student student
    ) {

        log.info("Request PUT /api/students/{}", id);

        return studentService.updateStudent(id, student);
    }

    // API xóa student
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {

        log.info("Request DELETE /api/students/{}", id);

        studentService.deleteStudent(id);

        return "Xóa thành công";
    }
}

package org.example.session12_bai4.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.session12_bai4.entity.Student;
import org.example.session12_bai4.exception.StudentNotFoundException;
import org.example.session12_bai4.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class StudentService {

    private final StudentRepository studentRepository;

    // Hàm lấy danh sách student
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Hàm lấy student theo id
    public Student getStudentById(Long id) {

        return studentRepository.findById(id)
                .orElseThrow(() -> {

                    log.warn("Không tìm thấy student với id: {}", id);

                    return new StudentNotFoundException(
                            "Không tìm thấy student với id: " + id
                    );
                });
    }

    // Hàm thêm student
    public Student createStudent(Student student) {

        log.info("Tạo mới student thành công");

        return studentRepository.save(student);
    }

    // Hàm cập nhật student
    public Student updateStudent(Long id, Student newStudent) {

        Student oldStudent = getStudentById(id);

        oldStudent.setStudentCode(newStudent.getStudentCode());
        oldStudent.setFullName(newStudent.getFullName());
        oldStudent.setMajor(newStudent.getMajor());
        oldStudent.setGpa(newStudent.getGpa());

        log.info("Cập nhật student thành công");

        return studentRepository.save(oldStudent);
    }

    // Hàm xóa student
    public void deleteStudent(Long id) {

        Student student = getStudentById(id);

        studentRepository.delete(student);

        log.info("Xóa student thành công");
    }
}
package org.example.session12_bai4.repository;


import org.example.session12_bai4.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
package com.student.api.repository;

import com.student.api.model.Student;
import java.util.List;
import java.util.Optional;

public interface StudentRepository {

    List<Student> findAll();

    Optional<Student> findById(Long id);

    Optional<Student> findByRegisterNumber(String registerNumber);

    Optional<Student> findByEmail(String email);

    Student save(Student student);

    boolean deleteById(Long id);
}

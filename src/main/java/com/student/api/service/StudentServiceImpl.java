package com.student.api.service;

import com.student.api.exception.DuplicateResourceException;
import com.student.api.exception.ResourceNotFoundException;
import com.student.api.model.Student;
import com.student.api.repository.StudentRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }

    @Override
    public Student createStudent(Student student) {
        normalizeStudent(student);
        validateUniqueness(student, null);
        student.setId(null);
        return studentRepository.save(student);
    }

    @Override
    public Student updateStudent(Long id, Student updated) {
        Student existing = getStudentById(id);
        normalizeStudent(updated);
        validateUniqueness(updated, id);

        existing.setName(updated.getName());
        existing.setRegisterNumber(updated.getRegisterNumber());
        existing.setEmail(updated.getEmail());
        existing.setPhoneNumber(updated.getPhoneNumber());
        existing.setDepartment(updated.getDepartment());
        existing.setYear(updated.getYear());
        existing.setGender(updated.getGender());

        return studentRepository.save(existing);
    }

    @Override
    public void deleteStudent(Long id) {
        if (!studentRepository.deleteById(id)) {
            throw new ResourceNotFoundException("Student not found with id: " + id);
        }
    }

    private void validateUniqueness(Student candidate, Long currentStudentId) {
        studentRepository.findByRegisterNumber(candidate.getRegisterNumber())
                .filter(found -> !found.getId().equals(currentStudentId))
                .ifPresent(found -> {
                    throw new DuplicateResourceException(
                            "Register number already exists: " + candidate.getRegisterNumber());
                });

        studentRepository.findByEmail(candidate.getEmail())
                .filter(found -> !found.getId().equals(currentStudentId))
                .ifPresent(found -> {
                    throw new DuplicateResourceException(
                            "Email already exists: " + candidate.getEmail());
                });
    }

    private void normalizeStudent(Student student) {
        student.setName(student.getName().trim());
        student.setRegisterNumber(student.getRegisterNumber().trim());
        student.setEmail(student.getEmail().trim().toLowerCase());
        student.setPhoneNumber(student.getPhoneNumber().trim());
        student.setDepartment(student.getDepartment().trim());
        student.setYear(student.getYear().trim());
        student.setGender(capitalize(student.getGender().trim()));
    }

    private String capitalize(String value) {
        if (value.isEmpty()) {
            return value;
        }
        return value.substring(0, 1).toUpperCase() + value.substring(1).toLowerCase();
    }
}

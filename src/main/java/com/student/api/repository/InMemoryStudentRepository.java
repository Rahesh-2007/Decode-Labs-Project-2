package com.student.api.repository;

import com.student.api.model.Student;
import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryStudentRepository implements StudentRepository {

    private final Map<Long, Student> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    @PostConstruct
    public void initSampleData() {
        save(new Student(
                null,
                "Aarav Sharma",
                "REG-2024-001",
                "aarav.sharma@example.com",
                "+919876543210",
                "Computer Science",
                "3rd Year",
                "Male"));
        save(new Student(
                null,
                "Priya Nair",
                "REG-2024-002",
                "priya.nair@example.com",
                "+919812345678",
                "Electronics",
                "2nd Year",
                "Female"));
        save(new Student(
                null,
                "Rohan Verma",
                "REG-2024-003",
                "rohan.verma@example.com",
                "+919900112233",
                "Mechanical",
                "4th Year",
                "Male"));
    }

    @Override
    public List<Student> findAll() {
        List<Student> students = new ArrayList<>(store.values());
        students.sort(Comparator.comparing(Student::getId));
        return students;
    }

    @Override
    public Optional<Student> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public Optional<Student> findByRegisterNumber(String registerNumber) {
        if (registerNumber == null) {
            return Optional.empty();
        }
        return store.values().stream()
                .filter(s -> s.getRegisterNumber().equalsIgnoreCase(registerNumber.trim()))
                .findFirst();
    }

    @Override
    public Optional<Student> findByEmail(String email) {
        if (email == null) {
            return Optional.empty();
        }
        return store.values().stream()
                .filter(s -> s.getEmail().equalsIgnoreCase(email.trim()))
                .findFirst();
    }

    @Override
    public Student save(Student student) {
        if (student.getId() == null) {
            student.setId(idGenerator.incrementAndGet());
        }
        store.put(student.getId(), student);
        return student;
    }

    @Override
    public boolean deleteById(Long id) {
        return store.remove(id) != null;
    }
}

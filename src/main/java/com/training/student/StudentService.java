
package com.training.student;

import java.util.List;

import org.springframework.stereotype.Service;

import com.training.student.model.Student;
import com.training.student.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository repository;

    // Constructor Injection
    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    // Register Student
    public void registerStudent(Student student) {

        if (student.getId() <= 0) {
            throw new IllegalArgumentException("Invalid Student ID");
        }

        if (student.getFullName() == null || student.getFullName().trim().isEmpty()) {
            throw new IllegalArgumentException("Student name is required");
        }

        if (student.getEmail() == null || !student.getEmail().contains("@")) {
            throw new IllegalArgumentException("Invalid email");
        }

        if (student.getCourse() == null || student.getCourse().trim().isEmpty()) {
            throw new IllegalArgumentException("Course is required");
        }

        if (student.getAge() <= 0) {
            throw new IllegalArgumentException("Invalid age");
        }

        if (repository.findById(student.getId()) != null) {
            throw new IllegalArgumentException("Student ID already exists");
        }

        repository.save(student);
        System.out.println("Student registered successfully!");
    }

    // Display All Students
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // Search Student
    public Student getStudentById(int id) {
        return repository.findById(id);
    }

    // Update Student
    public boolean updateStudent(Student student) {
        return repository.update(student);
    }

    // Delete Student
    public boolean deleteStudent(int id) {
        return repository.deleteById(id);
    }
}

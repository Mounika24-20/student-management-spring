
package com.training.student.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.training.student.model.Student;

@Repository
public class InMemoryStudentRepository implements StudentRepository {

    private List<Student> students = new ArrayList<>();

    @Override
    public void save(Student student) {
        students.add(student);
    }

    @Override
    public List<Student> findAll() {
        return students;
    }

    @Override
    public Student findById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    @Override
    public boolean update(Student updatedStudent) {
        Student existingStudent = findById(updatedStudent.getId());

        if (existingStudent != null) {
            existingStudent.setFullName(updatedStudent.getFullName());
            existingStudent.setEmail(updatedStudent.getEmail());
            existingStudent.setCourse(updatedStudent.getCourse());
            existingStudent.setAge(updatedStudent.getAge());
            return true;
        }

        return false;
    }

    @Override
    public boolean deleteById(int id) {
        Student student = findById(id);

        if (student != null) {
            students.remove(student);
            return true;
        }

        return false;
    }
}

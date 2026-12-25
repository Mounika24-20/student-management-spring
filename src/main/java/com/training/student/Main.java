
package com.training.student;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.training.student.StudentService;
import com.training.student.config.AppConfig;
import com.training.student.model.Student;

public class Main {

    public static void main(String[] args) {

        // Start Spring Container
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        // Get StudentService Bean
        StudentService service = context.getBean(StudentService.class);

        // Register Students
        service.registerStudent(
                new Student(1, "Mounika", "mounika@gmail.com", "Java", 21));

        service.registerStudent(
                new Student(2, "Priya", "priya@gmail.com", "Angular", 22));

        service.registerStudent(
                new Student(3, "Rahul", "rahul@gmail.com", "Python", 23));

        // Display All Students
        System.out.println("\n--- All Students ---");
        service.getAllStudents().forEach(System.out::println);

        // Search Student
        System.out.println("\n--- Search Student ---");
        System.out.println(service.getStudentById(1));

        // Update Student
        System.out.println("\n--- Update Student ---");
        Student updatedStudent =
                new Student(2, "Priya", "priya@gmail.com", "Spring", 22);

        System.out.println("Updated: " + service.updateStudent(updatedStudent));

        // Delete Student
        System.out.println("\n--- Delete Student ---");
        System.out.println("Deleted: " + service.deleteStudent(3));

        // Display Final Student List
        System.out.println("\n--- Final Student List ---");
        service.getAllStudents().forEach(System.out::println);

        // Close Spring Container
        context.close();
    }
}

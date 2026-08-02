package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.List;


public class StudentService {

    private List<Student> students = new ArrayList<>();

    // Add student with email (Constructor Overloading example)
    public Student addStudent(String firstName, String lastName, String email, String batch) throws InvalidInputException {
        InputValidator.validateString(firstName, "First Name");
        InputValidator.validateString(lastName, "Last Name");
        InputValidator.validateEmail(email);
        InputValidator.validateString(batch, "Batch");

        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName.trim(), lastName.trim(), email.trim(), batch.trim());
        students.add(student);
        return student;
    }

    // Add student without email (Method Overloading example)
    public Student addStudent(String firstName, String lastName, String batch) throws InvalidInputException {
        InputValidator.validateString(firstName, "First Name");
        InputValidator.validateString(lastName, "Last Name");
        InputValidator.validateString(batch, "Batch");

        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName.trim(), lastName.trim(), batch.trim());
        students.add(student);
        return student;
    }

    // Find student by ID using standard for-loop
    public Student getStudentById(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        throw new EntityNotFoundException("Student with ID " + id + " not found.");
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public boolean deactivateStudent(int id) {
        Student student = getStudentById(id);
        student.setActive(false);
        return true;
    }

    // Search students by name using simple loop
    public List<Student> searchStudentsByName(String nameQuery) {
        List<Student> result = new ArrayList<>();
        if (nameQuery == null || nameQuery.trim().isEmpty()) {
            return students;
        }

        String search = nameQuery.trim().toLowerCase();
        for (Student s : students) {
            if (s.getFullName().toLowerCase().contains(search)) {
                result.add(s);
            }
        }
        return result;
    }
}

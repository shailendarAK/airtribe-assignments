package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.EnrollmentStatus;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {

    private final List<Enrollment> enrollments = new ArrayList<>();
    private final StudentService studentService;
    private final CourseService courseService;

    public EnrollmentService(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    public Enrollment enrollStudent(int studentId, int courseId) throws InvalidInputException {
        InputValidator.validatePositiveId(studentId, "Student ID");
        InputValidator.validatePositiveId(courseId, "Course ID");

        // Validate existence of student and course
        Student student = studentService.getStudentById(studentId);
        if (!student.isActive()) {
            throw new InvalidInputException("Cannot enroll student (ID: " + studentId + ") because account is inactive.");
        }

        Course course = courseService.getCourseById(courseId);
        if (!course.isActive()) {
            throw new InvalidInputException("Cannot enroll in course (ID: " + courseId + ") because course is inactive.");
        }

        // Check if student is already actively enrolled using standard for-loop
        for (Enrollment e : enrollments) {
            if (e.getStudentId() == studentId && e.getCourseId() == courseId && e.getStatus() == EnrollmentStatus.ACTIVE) {
                throw new InvalidInputException("Student (ID: " + studentId + ") is already enrolled in Course (ID: " + courseId + ").");
            }
        }

        int enrollmentId = IdGenerator.getNextEnrollmentId();
        String today = LocalDate.now().toString();
        Enrollment enrollment = new Enrollment(enrollmentId, studentId, courseId, today);

        enrollments.add(enrollment);
        return enrollment;
    }

    public Enrollment getEnrollmentById(int enrollmentId) {
        for (Enrollment e : enrollments) {
            if (e.getId() == enrollmentId) {
                return e;
            }
        }
        throw new EntityNotFoundException("Enrollment with ID " + enrollmentId + " not found.");
    }

    public List<Enrollment> getAllEnrollments() {
        return enrollments;
    }

    // Get enrollments by student ID using standard for-loop
    public List<Enrollment> getEnrollmentsByStudentId(int studentId) {
        List<Enrollment> result = new ArrayList<>();
        for (Enrollment e : enrollments) {
            if (e.getStudentId() == studentId) {
                result.add(e);
            }
        }
        return result;
    }

    public boolean updateEnrollmentStatus(int enrollmentId, EnrollmentStatus newStatus) {
        Enrollment enrollment = getEnrollmentById(enrollmentId);
        enrollment.setStatus(newStatus);
        return true;
    }
}

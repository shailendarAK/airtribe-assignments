package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.List;


public class CourseService {

    private List<Course> courses = new ArrayList<>();

    public Course addCourse(String courseName, String description, int durationInWeeks) throws InvalidInputException {
        InputValidator.validateString(courseName, "Course Name");
        InputValidator.validateString(description, "Course Description");
        InputValidator.validatePositiveNumber(durationInWeeks, "Duration in Weeks");

        int id = IdGenerator.getNextCourseId();
        Course course = new Course(id, courseName.trim(), description.trim(), durationInWeeks);
        courses.add(course);
        return course;
    }

    // Find course by ID using standard for-loop
    public Course getCourseById(int courseId) {
        for (Course c : courses) {
            if (c.getId() == courseId) {
                return c;
            }
        }
        throw new EntityNotFoundException("Course with ID " + courseId + " not found.");
    }

    public List<Course> getAllCourses() {
        return courses;
    }

    public boolean toggleCourseStatus(int courseId, boolean active) {
        Course course = getCourseById(courseId);
        course.setActive(active);
        return true;
    }
}

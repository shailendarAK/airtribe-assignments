package com.airtribe.learntrack.util;

public class IdGenerator {
    private static int studentIdCounter = 100;
    private static int courseIdCounter = 500;
    private static int enrollmentIdCounter = 1000;
    private static int trainerIdCounter = 200;

    public static int getNextStudentId() {
        studentIdCounter = studentIdCounter + 1;
        return studentIdCounter;
    }

    public static int getNextCourseId() {
        courseIdCounter = courseIdCounter + 1;
        return courseIdCounter;
    }

    public static int getNextEnrollmentId() {
        enrollmentIdCounter = enrollmentIdCounter + 1;
        return enrollmentIdCounter;
    }

    public static int getNextTrainerId() {
        trainerIdCounter = trainerIdCounter + 1;
        return trainerIdCounter;
    }
}

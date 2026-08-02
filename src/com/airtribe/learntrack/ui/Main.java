package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.EnrollmentStatus;
import com.airtribe.learntrack.entity.Person;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.entity.Trainer;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private StudentService studentService = new StudentService();
    private CourseService courseService = new CourseService();
    private EnrollmentService enrollmentService = new EnrollmentService(studentService, courseService);
    private List<Trainer> trainers = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Main app = new Main();
        app.run();
    }

    public void run() {
        System.out.println("==========================================");
        System.out.println("   Welcome to LearnTrack Management System ");
        System.out.println("==========================================");

        boolean running = true;
        while (running) {
            printMainMenu();
            System.out.print("Select an option (1-5): ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    handleStudentMenu();
                    break;
                case "2":
                    handleCourseMenu();
                    break;
                case "3":
                    handleEnrollmentMenu();
                    break;
                case "4":
                    handleTrainerMenu();
                    break;
                case "5":
                    System.out.println("\nThank you for using LearnTrack. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("\n[!] Invalid option. Please enter a number between 1 and 5.");
                    break;
            }
        }
    }

    private void printMainMenu() {
        System.out.println("\n================ MAIN MENU ================");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("4. Trainer Management (Polymorphism Demo)");
        System.out.println("5. Exit");
        System.out.println("===========================================");
    }

    // ---------------------------------------------------------
    // STUDENT MANAGEMENT
    // ---------------------------------------------------------
    private void handleStudentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- STUDENT MANAGEMENT ---");
            System.out.println("1. Add New Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Deactivate Student");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter choice: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addStudentUI();
                    break;
                case "2":
                    viewAllStudentsUI();
                    break;
                case "3":
                    searchStudentByIdUI();
                    break;
                case "4":
                    deactivateStudentUI();
                    break;
                case "5":
                    back = true;
                    break;
                default:
                    System.out.println("[!] Invalid choice.");
                    break;
            }
        }
    }

    private void addStudentUI() {
        try {
            System.out.print("Enter First Name: ");
            String firstName = scanner.nextLine();
            System.out.print("Enter Last Name: ");
            String lastName = scanner.nextLine();
            System.out.print("Enter Email (Leave blank if unavailable): ");
            String email = scanner.nextLine().trim();
            System.out.print("Enter Batch (e.g. Cohort-2026): ");
            String batch = scanner.nextLine();

            Student student;
            if (email.isEmpty()) {
                // Constructor overloading: without email
                student = studentService.addStudent(firstName, lastName, batch);
            } else {
                // Constructor overloading: with email
                student = studentService.addStudent(firstName, lastName, email, batch);
            }
            System.out.println("\n[SUCCESS] Added: " + student.getDisplayName());
        } catch (InvalidInputException e) {
            System.out.println("\n[ERROR] " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\n[ERROR] An error occurred: " + e.getMessage());
        }
    }

    private void viewAllStudentsUI() {
        List<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("\n[INFO] No students registered yet.");
        } else {
            System.out.println("\n--- Registered Students ---");
            for (Student s : students) {
                System.out.println(" - " + s.getDisplayName());
            }
        }
    }

    private void searchStudentByIdUI() {
        try {
            System.out.print("Enter Student ID to search: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            Student student = studentService.getStudentById(id);
            System.out.println("\n[FOUND] " + student.getDisplayName());
        } catch (NumberFormatException e) {
            System.out.println("\n[ERROR] ID must be a valid number.");
        } catch (EntityNotFoundException e) {
            System.out.println("\n[ERROR] " + e.getMessage());
        }
    }

    private void deactivateStudentUI() {
        try {
            System.out.print("Enter Student ID to deactivate: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            studentService.deactivateStudent(id);
            System.out.println("\n[SUCCESS] Student ID " + id + " has been deactivated.");
        } catch (NumberFormatException e) {
            System.out.println("\n[ERROR] ID must be a valid number.");
        } catch (EntityNotFoundException e) {
            System.out.println("\n[ERROR] " + e.getMessage());
        }
    }

    // ---------------------------------------------------------
    // COURSE MANAGEMENT
    // ---------------------------------------------------------
    private void handleCourseMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- COURSE MANAGEMENT ---");
            System.out.println("1. Add New Course");
            System.out.println("2. View All Courses");
            System.out.println("3. Activate/Deactivate Course");
            System.out.println("4. Back to Main Menu");
            System.out.print("Enter choice: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addCourseUI();
                    break;
                case "2":
                    viewAllCoursesUI();
                    break;
                case "3":
                    toggleCourseStatusUI();
                    break;
                case "4":
                    back = true;
                    break;
                default:
                    System.out.println("[!] Invalid choice.");
                    break;
            }
        }
    }

    private void addCourseUI() {
        try {
            System.out.print("Enter Course Name: ");
            String name = scanner.nextLine();
            System.out.print("Enter Course Description: ");
            String desc = scanner.nextLine();
            System.out.print("Enter Duration (in weeks): ");
            int duration = Integer.parseInt(scanner.nextLine().trim());

            Course course = courseService.addCourse(name, desc, duration);
            System.out.println("\n[SUCCESS] Added: " + course);
        } catch (NumberFormatException e) {
            System.out.println("\n[ERROR] Duration must be a numeric value.");
        } catch (InvalidInputException e) {
            System.out.println("\n[ERROR] " + e.getMessage());
        }
    }

    private void viewAllCoursesUI() {
        List<Course> courses = courseService.getAllCourses();
        if (courses.isEmpty()) {
            System.out.println("\n[INFO] No courses created yet.");
        } else {
            System.out.println("\n--- Available Courses ---");
            for (Course c : courses) {
                System.out.println(" - " + c);
            }
        }
    }

    private void toggleCourseStatusUI() {
        try {
            System.out.print("Enter Course ID: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            Course course = courseService.getCourseById(id);
            boolean newStatus = !course.isActive();
            courseService.toggleCourseStatus(id, newStatus);
            String statusText = newStatus ? "ACTIVE" : "INACTIVE";
            System.out.println("\n[SUCCESS] Course ID " + id + " status set to: " + statusText);
        } catch (NumberFormatException e) {
            System.out.println("\n[ERROR] ID must be a numeric value.");
        } catch (EntityNotFoundException e) {
            System.out.println("\n[ERROR] " + e.getMessage());
        }
    }

    // ---------------------------------------------------------
    // ENROLLMENT MANAGEMENT
    // ---------------------------------------------------------
    private void handleEnrollmentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- ENROLLMENT MANAGEMENT ---");
            System.out.println("1. Enroll Student in Course");
            System.out.println("2. View Enrollments for a Student");
            System.out.println("3. Update Enrollment Status (COMPLETED / CANCELLED)");
            System.out.println("4. View All Enrollments");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter choice: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    enrollStudentUI();
                    break;
                case "2":
                    viewStudentEnrollmentsUI();
                    break;
                case "3":
                    updateEnrollmentStatusUI();
                    break;
                case "4":
                    viewAllEnrollmentsUI();
                    break;
                case "5":
                    back = true;
                    break;
                default:
                    System.out.println("[!] Invalid choice.");
                    break;
            }
        }
    }

    private void enrollStudentUI() {
        try {
            System.out.print("Enter Student ID: ");
            int studentId = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Enter Course ID: ");
            int courseId = Integer.parseInt(scanner.nextLine().trim());

            Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId);
            System.out.println("\n[SUCCESS] Enrollment Created: " + enrollment);
        } catch (NumberFormatException e) {
            System.out.println("\n[ERROR] IDs must be valid numbers.");
        } catch (InvalidInputException e) {
            System.out.println("\n[ERROR] Enrollment Failed: " + e.getMessage());
        } catch (EntityNotFoundException e) {
            System.out.println("\n[ERROR] Enrollment Failed: " + e.getMessage());
        }
    }

    private void viewStudentEnrollmentsUI() {
        try {
            System.out.print("Enter Student ID: ");
            int studentId = Integer.parseInt(scanner.nextLine().trim());
            studentService.getStudentById(studentId); // Check if student exists

            List<Enrollment> list = enrollmentService.getEnrollmentsByStudentId(studentId);
            if (list.isEmpty()) {
                System.out.println("\n[INFO] Student ID " + studentId + " has no enrollments.");
            } else {
                System.out.println("\n--- Enrollments for Student ID " + studentId + " ---");
                for (Enrollment e : list) {
                    System.out.println(" - " + e);
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("\n[ERROR] Student ID must be numeric.");
        } catch (EntityNotFoundException e) {
            System.out.println("\n[ERROR] " + e.getMessage());
        }
    }

    private void updateEnrollmentStatusUI() {
        try {
            System.out.print("Enter Enrollment ID: ");
            int enrollmentId = Integer.parseInt(scanner.nextLine().trim());
            System.out.println("Select Status: 1. COMPLETED  2. CANCELLED");
            System.out.print("Choice: ");
            String opt = scanner.nextLine().trim();

            EnrollmentStatus status;
            if (opt.equals("1")) {
                status = EnrollmentStatus.COMPLETED;
            } else if (opt.equals("2")) {
                status = EnrollmentStatus.CANCELLED;
            } else {
                System.out.println("\n[ERROR] Invalid status choice.");
                return;
            }

            enrollmentService.updateEnrollmentStatus(enrollmentId, status);
            System.out.println("\n[SUCCESS] Updated Enrollment ID " + enrollmentId + " status to " + status);
        } catch (NumberFormatException e) {
            System.out.println("\n[ERROR] Enrollment ID must be numeric.");
        } catch (EntityNotFoundException e) {
            System.out.println("\n[ERROR] " + e.getMessage());
        }
    }

    private void viewAllEnrollmentsUI() {
        List<Enrollment> enrollments = enrollmentService.getAllEnrollments();
        if (enrollments.isEmpty()) {
            System.out.println("\n[INFO] No enrollments found.");
        } else {
            System.out.println("\n--- All Enrollments ---");
            for (Enrollment e : enrollments) {
                System.out.println(" - " + e);
            }
        }
    }

    // ---------------------------------------------------------
    // TRAINER MANAGEMENT (Polymorphism Demo)
    // ---------------------------------------------------------
    private void handleTrainerMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- TRAINER MANAGEMENT (POLYMORPHISM DEMO) ---");
            System.out.println("1. Add New Trainer");
            System.out.println("2. View All Trainers (Polymorphism Demo)");
            System.out.println("3. Back to Main Menu");
            System.out.print("Enter choice: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addTrainerUI();
                    break;
                case "2":
                    viewTrainersUI();
                    break;
                case "3":
                    back = true;
                    break;
                default:
                    System.out.println("[!] Invalid choice.");
                    break;
            }
        }
    }

    private void addTrainerUI() {
        try {
            System.out.print("Enter First Name: ");
            String fn = scanner.nextLine();
            System.out.print("Enter Last Name: ");
            String ln = scanner.nextLine();
            System.out.print("Enter Email: ");
            String email = scanner.nextLine();
            System.out.print("Enter Specialization: ");
            String spec = scanner.nextLine();

            int id = IdGenerator.getNextTrainerId();
            Trainer trainer = new Trainer(id, fn.trim(), ln.trim(), email.trim(), spec.trim());
            trainers.add(trainer);
            System.out.println("\n[SUCCESS] Added Trainer: " + trainer.getDisplayName());
        } catch (Exception e) {
            System.out.println("\n[ERROR] Failed to add trainer: " + e.getMessage());
        }
    }

    private void viewTrainersUI() {
        if (trainers.isEmpty()) {
            System.out.println("\n[INFO] No trainers added yet.");
        } else {
            System.out.println("\n--- Displaying People Polymorphically ---");
            List<Person> peopleList = new ArrayList<>(trainers);
            for (Person p : peopleList) {
                System.out.println(" - " + p.getDisplayName());
            }
        }
    }
}

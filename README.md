# LearnTrack - Student & Course Management System

LearnTrack is a modular, console-based Student and Course Management System built in Core Java. It provides administrators with an interactive menu interface to manage students, courses, enrollments, and trainers.

---

## Features

- **Student Management**: Add students (with or without email using constructor overloading), view student rosters, search by ID, and deactivate accounts.
- **Course Management**: Create new courses with duration metrics, list available courses, and toggle active/inactive statuses.
- **Enrollment Management**: Enroll active students in active courses, view enrollments per student, update enrollment statuses (`ACTIVE`, `COMPLETED`, `CANCELLED`), and prevent duplicate active enrollments.
- **Trainer Management**: Demonstrate inheritance and polymorphism using the base `Person` class hierarchy.
- **Robust Input Validation & Exceptions**: Custom exception handling (`EntityNotFoundException`, `InvalidInputException`) prevents application crashes upon invalid input or missing entities.

---

## Class Architecture & Relationship Diagram

```mermaid
classDiagram
    class Person {
        <<abstract>>
        -int id
        -String firstName
        -String lastName
        -String email
        +getFullName() String
        +getDisplayName() String
    }

    class Student {
        -String batch
        -boolean active
        +Student(id, firstName, lastName, email, batch)
        +Student(id, firstName, lastName, batch)
        +getDisplayName() String
    }

    class Trainer {
        -String specialization
        +Trainer(id, firstName, lastName, email, specialization)
        +getDisplayName() String
    }

    class Course {
        -int id
        -String courseName
        -String description
        -int durationInWeeks
        -boolean active
    }

    class EnrollmentStatus {
        <<enumeration>>
        ACTIVE
        COMPLETED
        CANCELLED
    }

    class Enrollment {
        -int id
        -int studentId
        -int courseId
        -String enrollmentDate
        -EnrollmentStatus status
    }

    class IdGenerator {
        <<utility>>
        -static int studentIdCounter
        -static int courseIdCounter
        -static int enrollmentIdCounter
        -static int trainerIdCounter
        +getNextStudentId() static int
        +getNextCourseId() static int
        +getNextEnrollmentId() static int
        +getNextTrainerId() static int
    }

    class StudentService {
        -List~Student~ students
        +addStudent() Student
        +getStudentById(id) Student
        +getAllStudents() List~Student~
        +deactivateStudent(id) boolean
    }

    class CourseService {
        -List~Course~ courses
        +addCourse() Course
        +getCourseById(id) Course
        +getAllCourses() List~Course~
        +toggleCourseStatus(id, active) boolean
    }

    class EnrollmentService {
        -List~Enrollment~ enrollments
        -StudentService studentService
        -CourseService courseService
        +enrollStudent(studentId, courseId) Enrollment
        +getEnrollmentsByStudentId(studentId) List~Enrollment~
        +updateEnrollmentStatus(id, status) boolean
    }

    Person <|-- Student
    Person <|-- Trainer
    Enrollment --> EnrollmentStatus
    EnrollmentService --> StudentService
    EnrollmentService --> CourseService
    StudentService --> Student
    CourseService --> Course
    EnrollmentService --> Enrollment
```

---

## How to Compile and Run

### Prerequisites
- Java Development Kit (JDK 17 or higher, tested on JDK 25)

### 1. Compilation
Open a terminal in the project root directory and run:

```bash
# On Windows PowerShell
javac -d out (Get-ChildItem -Recurse -Filter *.java src | Select-Object -ExpandProperty FullName)

# On Linux / macOS / Bash
javac -d out $(find src -name "*.java")
```

### 2. Execution
Run the compiled `Main` UI class:

```bash
java -cp out com.airtribe.learntrack.ui.Main
```

---

## Documentation Links
- [Setup Instructions](file:///c:/Users/shailendra/IdeaProjects/Student%20and%20Course%20Management%20System/docs/Setup_Instructions.md)
- [JVM Basics](file:///c:/Users/shailendra/IdeaProjects/Student%20and%20Course%20Management%20System/docs/JVM_Basics.md)
- [Design Notes](file:///c:/Users/shailendra/IdeaProjects/Student%20and%20Course%20Management%20System/docs/Design_Notes.md)

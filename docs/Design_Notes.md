# Design Notes - LearnTrack System

This document outlines key technical design decisions made during the architectural implementation of the **LearnTrack** system.

---

## 1. Why `ArrayList` Was Used Instead of Standard Arrays (`T[]`)

In Java, standard arrays have a fixed size defined at allocation time. When designing management applications like LearnTrack where records (Students, Courses, Enrollments) are dynamically added and removed over time, fixed arrays introduce severe limitations:
- **Dynamic Resizing**: Standard arrays require manual array allocation, copying, and resizing code whenever capacity is reached. `ArrayList` handles dynamic resizing automatically behind the scenes.
- **Rich Operations**: `ArrayList` implements the `List` interface, providing convenient methods such as `.add()`, `.remove()`, `.contains()`, and integration with Java Streams/Iterators for searching and filtering.
- **Code Cleanliness**: Storing entities in `List<Student>`, `List<Course>`, and `List<Enrollment>` keeps service logic clean, expressive, and concise.

---

## 2. Where Static Members Were Used and Why

Static members belong to the class itself rather than individual instances. In LearnTrack, static members were primarily utilized in the utility package:

- **`IdGenerator` Utility (`studentIdCounter`, `courseIdCounter`, etc.)**:
  - **Why**: Unique ID generation must persist globally across all service operations without needing an instance of an ID generator object.
  - **Implementation**: `private static int studentIdCounter = 100;` combined with static methods like `public static int getNextStudentId()`. Every call increments and returns a unique, sequential ID shared system-wide.

- **`InputValidator` Constants & Methods**:
  - **Why**: Validation rules (such as regex patterns for email validation) are stateless functions. Making validation methods static allows services and UI components to invoke `InputValidator.validateEmail(...)` directly without instantiating objects.

---

## 3. Where Inheritance Was Used and What Was Gained From It

Inheritance was introduced using the **`Person` base class** hierarchy:

```text
       Person (Base Class)
      /      \
  Student   Trainer
```

### Implementation Details:
- `Person` defines common attributes shared by all human entities in the system (`id`, `firstName`, `lastName`, `email`) and common methods like `getFullName()` and `getDisplayName()`.
- `Student` extends `Person`, adding `batch` and `active` status.
- `Trainer` extends `Person`, adding `specialization`.

### Key Benefits Gained:
1. **Code Reusability & DRY Principle**: Common fields (name, email, ID) and methods are written once in `Person` rather than duplicated in both `Student` and `Trainer`.
2. **`super` Constructor Chaining**: `Student` and `Trainer` pass shared fields up to `Person` using `super(id, firstName, lastName, email)`, ensuring consistent initialization.
3. **Polymorphic Flexibility**: The `getDisplayName()` method is defined in `Person` and overridden in `Student` and `Trainer`. This allows treating lists of people polymorphically (`List<Person>`), invoking `getDisplayName()` on each item, and executing specialized behavior based on the actual underlying instance type.

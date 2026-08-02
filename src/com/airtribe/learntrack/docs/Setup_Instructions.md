# Setup Instructions

## JDK Version Used
- **JDK Version:** JDK 25 (Java 25.0.2 LTS)

### Verification Command & Output
```bash
java -version
```
```text
java version "25.0.2" 2026-01-20 LTS
```

---

## "Hello World" Program Explanation & Execution

### Source Code (`src/Main.java`)
The application features an entry point in `src/Main.java` using Java's implicitly declared class features:

```java
void main() {
    IO.println(String.format("Hello and welcome!"));

    for (int i = 1; i <= 5; i++) {
        IO.println("i = " + i);
    }
}
```

### Execution Steps
To execute the program from the terminal in the project root directory:

```bash
java --enable-preview --source 25 src/Main.java
```

### Output
```text
Hello and welcome!
i = 1
i = 2
i = 3
i = 4
i = 5
```

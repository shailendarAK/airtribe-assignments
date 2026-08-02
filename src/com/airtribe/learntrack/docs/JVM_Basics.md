# JVM Basics

## 1. JDK, JRE, and JVM

Java's core architecture relies on three interrelated components:

- **JVM (Java Virtual Machine)**: The core engine that executes Java applications. It reads compiled Java code (bytecode) and translates it into machine instructions specific to your operating system and hardware.
- **JRE (Java Runtime Environment)**: The environment required to **run** compiled Java applications. It includes the JVM along with standard Java libraries and core runtime components.
- **JDK (Java Development Kit)**: The complete toolkit required to **develop** Java applications. It contains the JRE plus development utilities like the Java compiler (`javac`), debugger, and archiver.

> **Hierarchy Summary:**  
> **JDK** = JRE + Development Tools (`javac`, etc.)  
> **JRE** = JVM + Class Libraries  

---

## 2. What is Bytecode?

**Bytecode** is an intermediate, platform-independent representation of your Java source code.

When you compile a Java file (`.java`), the Java compiler (`javac`) does not produce hardware-specific machine code. Instead, it generates `.class` files containing **bytecode instructions**. Bytecode acts as a universal language that is executed by the JVM rather than directly by the physical CPU.

---

## 3. What Does "Write Once, Run Anywhere" (WORA) Mean?

"Write Once, Run Anywhere" (WORA) is Java's foundational philosophy. It means a developer can write and compile Java code on one operating system (e.g., Windows), and that exact same compiled bytecode will run without modification or re-compilation on any other system (e.g., macOS, Linux, Android) that has a compatible JVM installed.

This cross-platform compatibility works because the Java compiler targets a single virtual standard—the JVM—rather than underlying computer hardware. Each operating system has its own tailored JVM implementation that interprets and translates generic bytecode into native machine instructions at runtime.

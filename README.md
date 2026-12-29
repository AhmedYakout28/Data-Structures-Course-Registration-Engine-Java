# Course Registration & Enrollment Engine (Java Custom Data Structures)

A desktop **student and course registration system** implemented in **Java** using **custom-built data structures** (without relying on built-in Java collections for core storage), featuring **Undo/Redo history**, **Merge Sort**, duplicate prevention, unit tests, and a **Java Swing GUI**.

## Data Structures & Algorithms
- **Singly Linked Lists:** Dynamic storage for students and courses (`studentnode`, `coursenode`).
- **Stacks (Undo / Redo):** Action history supporting reversible add, remove, and enrollment operations.
- **Merge Sort:** Deterministic ID-based sorting for students and courses.
- **Linear Search & Validation:** Duplicate prevention and enrollment constraint enforcement.

## Build, Run & Test
```bash
javac *.java
java UniversitySystemGUI
# Unit tests:
java UniversitySystemTest
```

## Team & Attribution
Developed as a **collaborative data structures & algorithms project**.
- **Ahmed Yakout** — Technical lead & project supervision, data-structure architecture review, and verification oversight.

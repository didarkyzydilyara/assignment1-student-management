# Assignment 1: Student Management System

## A. Project Overview
A console-based Java application demonstrating core Object-Oriented Programming (OOP) principles—**encapsulation**, **abstraction**, and **composition**. The system manages student profiles, tracks GPAs and credits, enrolls students into courses, and computes course and group statistics.

## B. Class Descriptions
- **`Student` (`src/Student.java`):** Encapsulates student data (`name`, `id`, `major`, `gpa`, `credits`) with `private` fields, a constructor (`gpa = 0.0`, `credits = 0`), getters/setters, and methods `addCredits()`, `updateGPA()`, `isHonors()`, and `toString()`.
- **`Course` (`src/Course.java`):** Uses composition (`Student[]` array) alongside `courseName` and `instructor`. Implements `addStudent()`, `courseAverageGPA()`, `highestCreditStudent()`, and `toString()`.
- **`Main` (`src/Main.java`):** Driver class that instantiates 5 students, enrolls them into a course, and runs static array-processing methods (`getTopStudent`, `countHonors`, `totalCredits`).

## C. Instructions to Compile and Run
```bash
cd src
javac *.java
java Main
```
D. Screenshot
![Program Output](docs/screenshots/Снимок экрана 2026-12-13 165229.png)

E. Reflection :
This assignment reinforced how to model real-world entities as Java classes using encapsulation and composition. The main challenge was safely handling null slots in fixed-size object arrays (Student[]) to prevent NullPointerException during GPA and credit calculations. Keeping fields private and validating updates via methods proved essential for keeping object data consistent.
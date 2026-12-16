# Assignment 1: Object-Oriented Student Management System

## A. Project Overview

This project is a small Java console application that models students and a course. It consists of three classes:

- **`Student`** — stores a student's data (name, ID, major, GPA, credits) and provides methods to update and query it.
- **`Course`** — holds an array of `Student` objects and calculates course statistics (average GPA, student with the most credits).
- **`Main`** — the driver program: creates students, modifies their data, builds a course, and processes a `Student[]` array with static methods `getTopStudent`, `countHonors` and `totalCredits`.

**Learned topics used in the project:**

| Topic | Where it is used |
|---|---|
| Data types, variables | Fields and local variables (`double gpa`, `int credits`, `String name`) |
| Conditions | Validation in setters, `isHonors()`, null/index checks |
| Loops | Averages, maximums, counting in `Course` and `Main` |
| Arrays | `Student[] students` in `Course`, `Student[] all` in `Main` |
| Classes, objects, constructors | `Student`, `Course` and their constructors |
| Encapsulation / data hiding | All fields are `private`, accessed only through getters/setters |
| Composition | `Course` *has* an array of `Student` objects |
| Error handling | `IllegalArgumentException` for invalid data, bounds check in `addStudent` |

## B. Class Descriptions

### Student

**Private fields:** `name`, `id`, `major`, `gpa`, `credits`.

**Constructor:** `Student(String name, String id, String major)` — sets name, ID and major (through validating setters) and initializes `gpa = 0.0`, `credits = 0`.

**Methods:**
- Getters and setters for all fields. Setters validate input: text fields must not be empty, GPA must be in `[0.0, 4.0]`, credits must not be negative.
- `addCredits(int c)` — increases credits; `c` must be positive.
- `updateGPA(double newGPA)` — sets the GPA (validated).
- `isHonors()` — returns `true` if GPA ≥ 3.5.
- `toString()` — formatted text with all fields and the honors status.

### Course

**Private fields:** `courseName`, `instructor`, `students[]`.

**Constructor:** `Course(String courseName, String instructor, int size)` — creates an empty roster of the given size.

**Methods:**
- `addStudent(Student s, int index)` — inserts a student at an index; prints an error and returns `false` for a `null` student or an invalid index.
- `courseAverageGPA()` — average GPA of enrolled students (0.0 if empty).
- `highestCreditStudent()` — enrolled student with the most credits (`null` if empty).
- `toString()` — course summary with the list of enrolled students.

**Composition:** `Course` owns a `Student[]` array, i.e. a course *has* students. The array is private and is never exposed directly; all access goes through `Course` methods.

### Main (driver)

Creates five students, updates their GPAs and credits, prints them, builds a `Course`, prints the highest-credit student and average GPA, demonstrates error handling, and then runs the Part 2 static methods:

```java
static Student getTopStudent(Student[] arr)
static int countHonors(Student[] arr)
static int totalCredits(Student[] arr)
```

## C. Instructions to Compile and Run

From the repository root:

```bash
cd src
javac *.java
java Main
```

Or, keeping class files out of the source folder:

```bash
javac -d out src/*.java
java -cp out Main
```

Requires JDK 8 or newer.

## D. Screenshots

Program output:

![Program output](docs/screenshots/program-output.png)

The same output as text is in [`docs/output.txt`](docs/output.txt).

## E. Reflection

While working on this assignment I learned how to design classes with private fields and expose them only through getters and setters, so that an object can never end up in an invalid state — for example, a GPA above 4.0 or negative credits is rejected immediately inside the setter. I also practiced composition by making `Course` hold an array of `Student` objects, and writing loops over arrays that skip empty (`null`) slots.

The main challenges were handling edge cases — an empty course, `null` students, invalid indexes — and deciding between returning an error value and throwing an exception. I used exceptions for invalid data and a boolean result with a message for a bad index. Encapsulation makes the code easier to maintain: validation lives in one place, internal details can change without breaking `Main`, and each class has a clear responsibility, which is the core benefit of OOP.

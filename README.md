# Assignment 1: Student Management System

## A. Project Overview

This is a simple Java console program about students and a course. The project has three classes:

- **Student** - keeps information about one student (name, id, major, GPA, credits).
- **Course** - keeps an array of students and can count the average GPA and find the student with the most credits.
- **Main** - the main program. It creates students, changes their GPA and credits, creates a course and prints the results. It also has three static methods for working with an array of students.

Topics used in this project: variables and data types, if/else, loops, arrays, classes and objects, constructors, private fields with getters and setters (encapsulation), and composition (a Course has students inside).

## B. Class Descriptions

### Student

Private fields: `name`, `id`, `major`, `gpa`, `credits`.

Constructor: takes `name`, `id`, `major`. GPA is set to 0.0 and credits to 0.

Methods:
- getters and setters for all fields (`setGpa` and `setCredits` check that the value is correct)
- `addCredits(int c)` - adds credits
- `updateGPA(double newGPA)` - changes GPA
- `isHonors()` - returns true if GPA is 3.5 or more
- `toString()` - returns the student's information as text

### Course

Private fields: `courseName`, `instructor`, `students[]`.

Constructor: takes `courseName`, `instructor` and the size of the array.

Methods:
- `addStudent(Student s, int index)` - puts a student in the array (prints an error if the index is wrong)
- `courseAverageGPA()` - average GPA of the students
- `highestCreditStudent()` - student with the most credits
- `toString()` - information about the course and its students

Composition: the Course class has an array of Student objects inside it, so a course "has" students.

### Main

Static methods for the array of students:
- `getTopStudent(Student[] arr)` - student with the highest GPA
- `countHonors(Student[] arr)` - number of honors students
- `totalCredits(Student[] arr)` - total credits of all students

## C. How to Compile and Run

```
cd src
javac *.java
java Main
```

## D. Screenshots

![Program output](docs/screenshots/program-output.png)

## E. Reflection

In this assignment I learned how to write classes in Java and how to use private fields with getters and setters. I also learned how to use an array of objects inside another class (composition) and how to go through an array with a loop. It was useful to see how a few small classes work together in one program.

The hardest part for me was working with the array in the Course class, because some places in the array can be empty (null), and I had to check this to avoid errors. Also I had to check the index in addStudent. Encapsulation is good because the data is protected: other classes can't put a wrong GPA directly, they must use the setter, and the check is written only in one place. This makes the code easier to read and to change.

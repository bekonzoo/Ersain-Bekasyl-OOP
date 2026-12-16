/**
 * Driver program for the Student Management System.
 */
public class Main {

    /** Returns the student with the highest GPA, or null for an empty/null array. */
    public static Student getTopStudent(Student[] arr) {
        if (arr == null) {
            return null;
        }
        Student top = null;
        for (Student s : arr) {
            if (s != null && (top == null || s.getGpa() > top.getGpa())) {
                top = s;
            }
        }
        return top;
    }

    /** Counts students with GPA >= 3.5. */
    public static int countHonors(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int count = 0;
        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }
        return count;
    }

    /** Sums credits of all students. */
    public static int totalCredits(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int total = 0;
        for (Student s : arr) {
            if (s != null) {
                total += s.getCredits();
            }
        }
        return total;
    }

    public static void main(String[] args) {
        // ----- Part 1: Students -----
        Student s1 = new Student("Aigerim Nurlanova", "S001", "Computer Science");
        Student s2 = new Student("Daniyar Sakenov", "S002", "Software Engineering");
        Student s3 = new Student("Madina Omarova", "S003", "Data Science");
        Student s4 = new Student("Alikhan Bekov", "S004", "Computer Science");
        Student s5 = new Student("Zarina Kasymova", "S005", "Information Systems");

        System.out.println("=== Initial state ===");
        System.out.println(s1);

        s1.updateGPA(3.8);
        s1.addCredits(90);
        s2.updateGPA(3.2);
        s2.addCredits(60);
        s3.updateGPA(3.9);
        s3.addCredits(105);
        s4.updateGPA(2.9);
        s4.addCredits(45);
        s5.updateGPA(3.5);
        s5.addCredits(75);

        System.out.println("\n=== Students after updates ===");
        Student[] all = {s1, s2, s3, s4, s5};
        for (Student s : all) {
            System.out.println(s);
        }

        // ----- Course (composition) -----
        Course course = new Course("Object-Oriented Programming", "Dr. Ivanov", 4);
        course.addStudent(s1, 0);
        course.addStudent(s2, 1);
        course.addStudent(s3, 2);
        course.addStudent(s4, 3);

        System.out.println("\n=== Course ===");
        System.out.println(course);
        System.out.println("Highest-credit student: " + course.highestCreditStudent().getName());
        System.out.printf("Average GPA: %.2f%n", course.courseAverageGPA());

        // ----- Error handling demo -----
        System.out.println("\n=== Error handling ===");
        course.addStudent(s5, 10);
        try {
            s5.updateGPA(5.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            s5.addCredits(-3);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        // ----- Part 2: Array processing -----
        System.out.println("\n=== Array processing ===");
        Student top = getTopStudent(all);
        System.out.println("Top student: " + top.getName() + " (GPA " + top.getGpa() + ")");
        System.out.println("Honors students: " + countHonors(all));
        System.out.println("Total credits: " + totalCredits(all));
    }
}

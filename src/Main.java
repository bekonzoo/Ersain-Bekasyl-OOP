public class Main {

    // returns student with the highest GPA
    public static Student getTopStudent(Student[] arr) {
        Student top = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i].getGpa() > top.getGpa()) {
                top = arr[i];
            }
        }
        return top;
    }

    // counts students with GPA >= 3.5
    public static int countHonors(Student[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].isHonors()) {
                count++;
            }
        }
        return count;
    }

    // sum of credits of all students
    public static int totalCredits(Student[] arr) {
        int total = 0;
        for (int i = 0; i < arr.length; i++) {
            total = total + arr[i].getCredits();
        }
        return total;
    }

    public static void main(String[] args) {
        // create students
        Student s1 = new Student("Aigerim Nurlanova", "S001", "Computer Science");
        Student s2 = new Student("Daniyar Sakenov", "S002", "Software Engineering");
        Student s3 = new Student("Madina Omarova", "S003", "Data Science");
        Student s4 = new Student("Alikhan Bekov", "S004", "Computer Science");
        Student s5 = new Student("Zarina Kasymova", "S005", "Information Systems");

        // change GPA and credits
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

        System.out.println("--- Students ---");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s5);

        // course
        Course course = new Course("Object-Oriented Programming", "Dr. Ivanov", 4);
        course.addStudent(s1, 0);
        course.addStudent(s2, 1);
        course.addStudent(s3, 2);
        course.addStudent(s4, 3);

        System.out.println();
        System.out.println("--- Course ---");
        System.out.println(course);
        System.out.println("Highest credit student: " + course.highestCreditStudent().getName());
        System.out.println("Average GPA: " + course.courseAverageGPA());

        // checking errors
        System.out.println();
        System.out.println("--- Errors ---");
        course.addStudent(s5, 10);
        s5.updateGPA(5.0);
        s5.addCredits(-3);

        // array processing
        Student[] all = {s1, s2, s3, s4, s5};

        System.out.println();
        System.out.println("--- Array processing ---");
        Student top = getTopStudent(all);
        System.out.println("Top student: " + top.getName() + " (GPA " + top.getGpa() + ")");
        System.out.println("Honors students: " + countHonors(all));
        System.out.println("Total credits: " + totalCredits(all));
    }
}

public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new Student[size];
    }

    public String getCourseName() {
        return courseName;
    }

    public String getInstructor() {
        return instructor;
    }

    // puts student into the array at the given index
    public void addStudent(Student s, int index) {
        if (index < 0 || index >= students.length) {
            System.out.println("Wrong index: " + index);
        } else if (s == null) {
            System.out.println("Student is null");
        } else {
            students[index] = s;
        }
    }

    // average GPA of all students in the course
    public double courseAverageGPA() {
        double sum = 0;
        int count = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                sum = sum + students[i].getGpa();
                count++;
            }
        }
        if (count == 0) {
            return 0;
        }
        return sum / count;
    }

    // student with the biggest number of credits
    public Student highestCreditStudent() {
        Student best = null;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                if (best == null || students[i].getCredits() > best.getCredits()) {
                    best = students[i];
                }
            }
        }
        return best;
    }

    public String toString() {
        String result = "Course: " + courseName + ", Instructor: " + instructor
                + ", Average GPA: " + courseAverageGPA() + "\nStudents:";
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                result = result + "\n - " + students[i].getName();
            }
        }
        return result;
    }
}

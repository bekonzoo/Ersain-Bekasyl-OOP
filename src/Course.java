/**
 * Represents a course that holds an array of Student objects (composition).
 */
public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    /**
     * Creates a course with a fixed-size roster.
     */
    public Course(String courseName, String instructor, int size) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name must not be empty.");
        }
        if (instructor == null || instructor.trim().isEmpty()) {
            throw new IllegalArgumentException("Instructor must not be empty.");
        }
        if (size <= 0) {
            throw new IllegalArgumentException("Course size must be positive.");
        }
        this.courseName = courseName.trim();
        this.instructor = instructor.trim();
        this.students = new Student[size];
    }

    public String getCourseName() {
        return courseName;
    }

    public String getInstructor() {
        return instructor;
    }

    /** Inserts a student at the given index. Returns true on success. */
    public boolean addStudent(Student s, int index) {
        if (s == null) {
            System.out.println("Error: cannot add a null student.");
            return false;
        }
        if (index < 0 || index >= students.length) {
            System.out.println("Error: index " + index + " is out of bounds (0.." + (students.length - 1) + ").");
            return false;
        }
        students[index] = s;
        return true;
    }

    /** Returns the number of enrolled (non-null) students. */
    public int enrolledCount() {
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                count++;
            }
        }
        return count;
    }

    /** Average GPA over enrolled students; 0.0 if nobody is enrolled. */
    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                sum += s.getGpa();
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }

    /** Returns the enrolled student with the most credits, or null if none. */
    public Student highestCreditStudent() {
        Student best = null;
        for (Student s : students) {
            if (s != null && (best == null || s.getCredits() > best.getCredits())) {
                best = s;
            }
        }
        return best;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Course{name='%s', instructor='%s', capacity=%d, enrolled=%d, avgGPA=%.2f}",
                courseName, instructor, students.length, enrolledCount(), courseAverageGPA()));
        for (Student s : students) {
            if (s != null) {
                sb.append("\n  - ").append(s.getName());
            }
        }
        return sb.toString();
    }
}

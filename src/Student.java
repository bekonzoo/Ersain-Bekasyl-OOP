/**
 * Represents a university student.
 * All fields are private (encapsulation); access is only via getters/setters.
 */
public class Student {
    private static final double MAX_GPA = 4.0;
    private static final double HONORS_THRESHOLD = 3.5;

    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    /**
     * Creates a student with GPA = 0.0 and credits = 0.
     */
    public Student(String name, String id, String major) {
        setName(name);
        setId(id);
        setMajor(major);
        this.gpa = 0.0;
        this.credits = 0;
    }

    // ---------- Getters ----------
    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public String getMajor() {
        return major;
    }

    public double getGpa() {
        return gpa;
    }

    public int getCredits() {
        return credits;
    }

    // ---------- Setters (with validation) ----------
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name must not be empty.");
        }
        this.name = name.trim();
    }

    public void setId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID must not be empty.");
        }
        this.id = id.trim();
    }

    public void setMajor(String major) {
        if (major == null || major.trim().isEmpty()) {
            throw new IllegalArgumentException("Major must not be empty.");
        }
        this.major = major.trim();
    }

    public void setGpa(double gpa) {
        if (gpa < 0.0 || gpa > MAX_GPA) {
            throw new IllegalArgumentException("GPA must be between 0.0 and " + MAX_GPA + ".");
        }
        this.gpa = gpa;
    }

    public void setCredits(int credits) {
        if (credits < 0) {
            throw new IllegalArgumentException("Credits must not be negative.");
        }
        this.credits = credits;
    }

    // ---------- Utility methods ----------

    /** Increases earned credits by c (c must be positive). */
    public void addCredits(int c) {
        if (c <= 0) {
            throw new IllegalArgumentException("Credits to add must be positive.");
        }
        this.credits += c;
    }

    /** Sets the GPA to newGPA (validated through the setter). */
    public void updateGPA(double newGPA) {
        setGpa(newGPA);
    }

    /** Returns true if GPA is at least 3.5. */
    public boolean isHonors() {
        return gpa >= HONORS_THRESHOLD;
    }

    @Override
    public String toString() {
        return String.format("Student{name='%s', id='%s', major='%s', gpa=%.2f, credits=%d, honors=%b}",
                name, id, major, gpa, credits, isHonors());
    }
}

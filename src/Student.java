public class Student {
    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    public Student(String name, String id, String major) {
        this.name = name;
        this.id = id;
        this.major = major;
        this.gpa = 0.0;
        this.credits = 0;
    }

    // getters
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

    // setters
    public void setName(String name) {
        this.name = name;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public void setGpa(double gpa) {
        // GPA must be from 0 to 4
        if (gpa >= 0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            System.out.println("Wrong GPA: " + gpa);
        }
    }

    public void setCredits(int credits) {
        if (credits >= 0) {
            this.credits = credits;
        } else {
            System.out.println("Wrong credits: " + credits);
        }
    }

    // adds credits to the student
    public void addCredits(int c) {
        if (c > 0) {
            credits = credits + c;
        } else {
            System.out.println("Credits must be more than 0");
        }
    }

    public void updateGPA(double newGPA) {
        setGpa(newGPA);
    }

    // true if gpa is 3.5 or higher
    public boolean isHonors() {
        return gpa >= 3.5;
    }

    public String toString() {
        return "Name: " + name + ", ID: " + id + ", Major: " + major
                + ", GPA: " + gpa + ", Credits: " + credits;
    }
}

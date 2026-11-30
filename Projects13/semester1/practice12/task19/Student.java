package semester1.practice12.task19;

public class Student {
    private String id;
    private String fullName;
    private double gpa;
    public Student(String id, String fullName, double gpa) {
        this.id = id;
        this.fullName = fullName;
        this.gpa = gpa;
    }
    public String getId() {
        return id;
    }
    public String getFullName() {
        return fullName;
    }
    public double getGpa() {
        return gpa;
    }
    public void setGpa(double gpa) {
        this.gpa = gpa;
    }
    @Override
    public String toString() {
        return "Student{id='" + id + "', fullName='" + fullName + "', gpa=" + gpa + "}";
    }
}

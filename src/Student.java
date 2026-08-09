public class Student {

    String name;
    int id;
    double cgpa;

    // Constructor
    public Student(String name, int id, double cgpa) {
        this.name = name;
        this.id = id;
        this.cgpa = cgpa;
    }

    // Student information দেখানোর method
    public void showInfo() {
        System.out.println("Student Name: " + name);
        System.out.println("Student ID: " + id);
        System.out.println("CGPA: " + cgpa);
    }

    // CGPA check করার method
    public void checkResult() {
        if (cgpa >= 2.00) {
            System.out.println("Result: Passed");
        } else {
            System.out.println("Result: Failed");
        }
    }
}
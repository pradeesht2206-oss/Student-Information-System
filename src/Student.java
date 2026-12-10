
public class Student {

    String name;
    int age;
    String grade;
    String studentId;
    String contact;

    Student(String name, int age, String grade,
            String studentId, String contact) {

        if (age <= 0) {
            throw new IllegalArgumentException("Age must be positive");
        }

        if (!grade.equalsIgnoreCase("A") &&
            !grade.equalsIgnoreCase("B") &&
            !grade.equalsIgnoreCase("C")) {
            throw new IllegalArgumentException("Invalid grade");
        }

        this.name = name;
        this.age = age;
        this.grade = grade.toUpperCase();
        this.studentId = studentId;
        this.contact = contact;
    }

    void displayDetails() {
        System.out.println("Student Details");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Grade: " + grade);
        System.out.println("Student ID: " + studentId);
        System.out.println("Contact: " + contact);
    }

    public static void main(String[] args) {

        Student student = new Student(
            "Pradeesh", 20, "A",
            "ST101", "9876543210"
        );

        student.displayDetails();
    }
}


import java.util.Scanner;
import java.util.ArrayList;

public class StudentInformationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== STUDENT INFORMATION SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Search Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();
            
                    System.out.print("Enter age: ");

while (!sc.hasNextInt()) {
    System.out.println("Invalid input! Please enter a number.");
    sc.nextLine();
    System.out.print("Enter age: ");
}

int age = sc.nextInt();
sc.nextLine();


                    System.out.print("Enter grade (A/B/C): ");
                    String grade = sc.nextLine();

                    System.out.print("Enter student ID: ");
                    String studentId = sc.nextLine();

                    System.out.print("Enter contact: ");
                    String contact = sc.nextLine();

                    try {
                        Student student = new Student(
                            name, age, grade, studentId, contact
                        );

                        students.add(student);
                        System.out.println("Student added successfully!");

                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                
case 2:
    if (students.isEmpty()) {
        System.out.println("No student records found.");
    } else {
        System.out.println("\n---------------- STUDENT RECORDS ----------------");

        System.out.printf("%-20s %-5s %-8s %-12s %-15s%n",
                "Name", "Age", "Grade", "Student ID", "Contact");

        System.out.println("---------------------------------------------------------------");

        for (Student s : students) {
            System.out.printf("%-20s %-5d %-8s %-12s %-15s%n",
                    s.name, s.age, s.grade, s.studentId, s.contact);
        }

        System.out.println("---------------------------------------------------------------");
    }
    break;


                case 3:
    System.out.print("Enter Student ID to update: ");
    String updateId = sc.nextLine();

    boolean updateFound = false;

    for (Student s : students) {
        if (s.studentId.equals(updateId)) {
            updateFound = true;

            System.out.print("Enter new name: ");
            s.name = sc.nextLine();

            System.out.print("Enter new age: ");
            int newAge = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter new grade (A/B/C): ");
            String newGrade = sc.nextLine().toUpperCase();

            if (newAge > 0 &&
                (newGrade.equals("A") ||
                 newGrade.equals("B") ||
                 newGrade.equals("C"))) {

                s.age = newAge;
                s.grade = newGrade;
                System.out.println("Student updated successfully!");
            } else {
                System.out.println("Invalid age or grade.");
            }

            updateFound = true;
            break;
        }
    }

    if (!updateFound) {
        System.out.println("Student not found.");
    }
    break;
                case 4:
    System.out.print("Enter Student ID to delete: ");
    String deleteId = sc.nextLine();

    boolean deleted = false;

    for (int i = 0; i < students.size(); i++) {
        if (students.get(i).studentId.equals(deleteId)) {
            students.remove(i);
            System.out.println("Student deleted successfully!");
            deleted = true;
            break;
        }
    }

    if (!deleted) {
        System.out.println("Student not found.");
    }
    break;


                
case 5:
    System.out.println("1. Search by Student ID");
    System.out.println("2. Search by Student Name");
    System.out.print("Enter your choice: ");
    int searchChoice = sc.nextInt();
    sc.nextLine();

    boolean found = false;

    if (searchChoice == 1) {
        System.out.print("Enter Student ID: ");
        String searchId = sc.nextLine();

        for (Student s : students) {
            if (s.studentId.equalsIgnoreCase(searchId)) {
                System.out.println("Student Found:");
                s.displayDetails();
                found = true;
                break;
            }
        }

    } else if (searchChoice == 2) {
        System.out.print("Enter Student Name: ");
        String searchName = sc.nextLine();

        for (Student s : students) {
            if (s.name.equalsIgnoreCase(searchName)) {
                System.out.println("Student Found:");
                s.displayDetails();
                found = true;
            }
        }

    } else {
        System.out.println("Invalid search choice.");
        break;
    }

    if (!found) {
        System.out.println("Student not found.");
    }
    break;


                case 6:
                    System.out.println("Exiting Student Information System");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}

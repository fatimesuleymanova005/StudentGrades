package studentmanagement;

import java.util.List;
import java.util.Scanner;

public class StudentApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {
            System.out.println("\n--- 🎓 Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student City");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Name: ");
                    String name = sc.next();
                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    System.out.print("Grade: ");
                    int grade = sc.nextInt();
                    System.out.print("City: ");
                    String city = sc.next();
                    dao.addStudent(new Student(name, age, grade, city));
                }
                case 2 -> {
                    List<Student> list = dao.getAllStudents();
                    System.out.println("\nID    Name            Age   Grd  City");
                    System.out.println("------------------------------------------");
                    list.forEach(System.out::println);
                }
                case 3 -> {
                    System.out.print("Enter ID to update: ");
                    int id = sc.nextInt();
                    System.out.print("New city: ");
                    String city = sc.next();
                    dao.updateStudent(id, city);
                }
                case 4 -> {
                    System.out.print("Enter ID to delete: ");
                    int id = sc.nextInt();
                    dao.deleteStudent(id);
                }
                case 5 -> {
                    System.out.println("👋 Exiting...");
                    System.exit(0);
                }
                default -> System.out.println("⚠️ Invalid choice!");
            }
        }
    }
}

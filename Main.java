import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        try (Scanner s = new Scanner(System.in)) {
            StudentManager manager = new StudentManager();

            while (true) {
                System.out.println("\n--- Student Management System ---");
                System.out.println("1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Search Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = s.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("ID: ");
                    int id = s.nextInt();
                    s.nextLine();

                    System.out.print("Name: ");
                    String name = s.nextLine();

                    System.out.print("Age: ");
                    int age = s.nextInt();
                    s.nextLine();

                    System.out.print("Course: ");
                    String course = s.nextLine();

                    manager.addStudent(new Student(id, name, age, course));
                }
                case 2 -> manager.viewStudents();
                case 3 -> {
                    System.out.print("Enter ID to search: ");
                    manager.searchStudent(s.nextInt());
                }
                case 4 -> {
                    System.out.print("Enter ID to delete: ");
                    manager.deleteStudent(s.nextInt());
                }
                case 5 -> {
                    System.out.println("Exiting...");
                    System.exit(0);
                }
                    default -> System.out.println("Invalid choice!");
                }
            }
            }
        }
    }
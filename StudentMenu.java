package student;
import java.util.Scanner;
public class StudentMenu {
    public static void show() {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n--- STUDENT MENU ---");
            System.out.println("1. View Courses");
            System.out.println("2. Back");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1 -> RegistrationDAO.viewCourses();
                case 2 -> System.out.println("Returning...");
                default -> System.out.println("Invalid choice");
            }
        } while (choice != 2);
    }
}

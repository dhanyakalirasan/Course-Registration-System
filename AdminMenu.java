package admin;
import java.util.Scanner;
public class AdminMenu {
    public static void show() {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. Add Student");
            System.out.println("2. Add Course");
            System.out.println("3. View Students");
            System.out.println("4. View Courses");
            System.out.println("5. Back");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1 -> {
                    System.out.print("Student ID: ");
                    int sid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Student Name: ");
                    String sname = sc.nextLine();
                    StudentDAO.addStudent(sid, sname);
                }
                case 2 -> {
                    System.out.print("Course ID: ");
                    int cid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Course Name: ");
                    String cname = sc.nextLine();
                    CourseDAO.addCourse(cid, cname);
                }
                case 3 -> StudentDAO.viewStudents();
                case 4 -> CourseDAO.viewCourses();
                case 5 -> System.out.println("Returning...");
                default -> System.out.println("Invalid choice");
            }
        } while (choice != 5);
    }
}

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        RegistrationSystem system = new RegistrationSystem();
        Scanner scanner = new Scanner(System.in);

        // بيانات تجريبية جاهزة لتسهيل العرض قدام الدكتور
        system.addStudent("S101", "Sara Ahmad");
        system.addCourse("CS101", "Intro to Programming", 2);
        system.addCourse("SE201", "Software Engineering", 30);

        while (true) {
            System.out.println("\n=== Course Registration System ===");
            System.out.println("1. Add Student");
            System.out.println("2. Add Course");
            System.out.println("3. Display Available Courses");
            System.out.println("4. Register Student in a Course");
            System.out.println("5. Display Student's Registered Courses");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter Student ID: ");
                    String sId = scanner.nextLine();
                    System.out.print("Enter Student Name: ");
                    String sName = scanner.nextLine();
                    if (system.addStudent(sId, sName)) {
                        System.out.println("Student added successfully!");
                    } else {
                        System.out.println("Failed: Student ID already exists.");
                    }
                    break;

                case "2":
                    System.out.print("Enter Course Code: ");
                    String cCode = scanner.nextLine();
                    System.out.print("Enter Course Title: ");
                    String cTitle = scanner.nextLine();
                    System.out.print("Enter Capacity: ");
                    int cap = Integer.parseInt(scanner.nextLine());
                    if (system.addCourse(cCode, cTitle, cap)) {
                        System.out.println("Course added successfully!");
                    } else {
                        System.out.println("Failed: Invalid course or already exists.");
                    }
                    break;

                case "3":
                    system.displayAvailableCourses();
                    break;

                case "4":
                    System.out.print("Enter Student ID: ");
                    String regSId = scanner.nextLine();
                    System.out.print("Enter Course Code: ");
                    String regCCode = scanner.nextLine();
                    if (system.registerStudent(regSId, regCCode)) {
                        System.out.println("Registration successful!");
                    } else {
                        System.out.println("Registration failed (Full, duplicate, or not found).");
                    }
                    break;

                case "5":
                    System.out.print("Enter Student ID: ");
                    String searchId = scanner.nextLine();
                    system.displayStudentCourses(searchId);
                    break;

                case "6":
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}

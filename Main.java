
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== EVENTRIX =====");
            System.out.print("Welcome to Eventrix-Event Management");
            System.out.println("\n\n===== STUDENT =====");
            System.out.println("1. View All Events");
            System.out.println("2. Register for an Event");
            System.out.println("3. View my registrations");
            System.out.println("\n===== ADMIN =====");
            System.out.println("4. View All Registrations");
            System.out.println("5. Add Event");
            System.out.println("6. Update Event");
            System.out.println("7. Delete Event");
            System.out.println("8. Exit");
            System.out.print("\nEnter your choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                scanner.nextLine();
                continue;
            }

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    EventDAO.viewAllEvents();
                    break;

                case 2:
                    System.out.print("Enter your Student ID: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid Student ID.");
                        scanner.nextLine();
                        break;
                    }
                    int studentId = scanner.nextInt();

                    System.out.print("Enter Event ID: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid Event ID.");
                        scanner.nextLine();
                        break;
                    }
                    int eventId = scanner.nextInt();

                    RegistrationDAO.registerStudent(studentId, eventId);
                    break;
                
                case 3:
                    System.out.print("Enter Student ID: ");
                    studentId = scanner.nextInt();
                    RegistrationDAO.viewMyRegistrations(studentId);
                    break;
                case 4:
                    RegistrationDAO.viewAllRegistrations();
                    break;

                case 5:
                    AdminDAO.addEvent(scanner);
                    break;
                
                case 6:
                    AdminDAO.updateEvent(scanner);
                    break;

                case 7:
                    AdminDAO.deleteEvent(scanner);
                    break;
                case 8:
                    System.out.println("Thank you for using Eventrix!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}


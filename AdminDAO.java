
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Date;
import java.util.Scanner;

public class AdminDAO {

    public static void addEvent(Scanner scanner) {

        scanner.nextLine(); // Clear the previous newline

        System.out.print("Enter event name: ");
        String name = scanner.nextLine();

        System.out.print("Enter event description: ");
        String description = scanner.nextLine();

        System.out.print("Enter event date (YYYY-MM-DD): ");
        String dateInput = scanner.nextLine();

        System.out.print("Enter venue: ");
        String venue = scanner.nextLine();

        System.out.print("Enter event capacity: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid capacity.");
            scanner.nextLine();
            return;
        }
        int capacity = scanner.nextInt();

        if (capacity <= 0) {
            System.out.println("Capacity must be greater than zero.");
            return;
        }

        String sql = "INSERT INTO Event "
                + "(event_name, description, event_date, venue, capacity) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, description);
            ps.setDate(3, Date.valueOf(dateInput));
            ps.setString(4, venue);
            ps.setInt(5, capacity);

            ps.executeUpdate();

            System.out.println("Event added successfully!");

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid date. Use YYYY-MM-DD.");
        } catch (SQLException e) {
            System.out.println("Unable to add event.");
            e.printStackTrace();
        }
    }
    
public static void updateEvent(Scanner scanner) {
    System.out.print("Enter Event ID to update: ");

    if (!scanner.hasNextInt()) {
        System.out.println("Invalid Event ID.");
        scanner.nextLine();
        return;
    }

    int eventId = scanner.nextInt();
    scanner.nextLine();

    System.out.print("Enter new event name: ");
    String name = scanner.nextLine();

    System.out.print("Enter new description: ");
    String description = scanner.nextLine();

    System.out.print("Enter new date (YYYY-MM-DD): ");
    String date = scanner.nextLine();

    System.out.print("Enter new venue: ");
    String venue = scanner.nextLine();

    System.out.print("Enter new capacity: ");

    if (!scanner.hasNextInt()) {
        System.out.println("Invalid capacity.");
        scanner.nextLine();
        return;
    }

    int capacity = scanner.nextInt();

    if (capacity <= 0) {
        System.out.println("Capacity must be greater than zero.");
        return;
    }

    String sql = "UPDATE Event SET event_name=?, description=?, " +
                 "event_date=?, venue=?, capacity=? WHERE event_id=?";

    try (java.sql.Connection con = DBConnection.getConnection();
         java.sql.PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, name);
        ps.setString(2, description);
        ps.setDate(3, java.sql.Date.valueOf(date));
        ps.setString(4, venue);
        ps.setInt(5, capacity);
        ps.setInt(6, eventId);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Event updated successfully!");
        } else {
            System.out.println("Event ID not found.");
        }

    } catch (IllegalArgumentException e) {
        System.out.println("Invalid date. Use YYYY-MM-DD.");
    } catch (java.sql.SQLException e) {
        System.out.println("Unable to update event.");
        e.printStackTrace();
    }
}

public static void deleteEvent(Scanner scanner) {
    System.out.print("Enter Event ID to delete: ");

    if (!scanner.hasNextInt()) {
        System.out.println("Invalid Event ID.");
        scanner.nextLine();
        return;
    }

    int eventId = scanner.nextInt();

    String sql = "DELETE FROM Event WHERE event_id=?";

    try (java.sql.Connection con = DBConnection.getConnection();
         java.sql.PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, eventId);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Event deleted successfully!");
        } else {
            System.out.println("Event ID not found.");
        }

    } catch (java.sql.SQLException e) {
        System.out.println(
            "Unable to delete event. It may have existing registrations."
        );
    }
}

}


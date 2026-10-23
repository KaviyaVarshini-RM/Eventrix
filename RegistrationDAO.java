
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RegistrationDAO {

    public static void registerStudent(int studentId, int eventId) {

        String checkStudent =
                "SELECT student_id FROM Student WHERE student_id = ?";

        String checkEvent =
                "SELECT event_id, capacity FROM Event WHERE event_id = ?";

        String countRegistrations =
                "SELECT COUNT(*) FROM Registration WHERE event_id = ?";

        String insertRegistration =
                "INSERT INTO Registration (student_id, event_id) VALUES (?, ?)";

        try (Connection connection = DBConnection.getConnection()) {

            // 1. Check whether the student exists
            try (PreparedStatement ps =
                         connection.prepareStatement(checkStudent)) {

                ps.setInt(1, studentId);

                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        System.out.println("Student ID not found.");
                        return;
                    }
                }
            }

            // 2. Check whether the event exists
            int capacity;

            try (PreparedStatement ps =
                         connection.prepareStatement(checkEvent)) {

                ps.setInt(1, eventId);

                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        System.out.println("Event ID not found.");
                        return;
                    }

                    capacity = rs.getInt("capacity");
                }
            }

            // 3. Check event capacity
            try (PreparedStatement ps =
                         connection.prepareStatement(countRegistrations)) {

                ps.setInt(1, eventId);

                try (ResultSet rs = ps.executeQuery()) {
                    rs.next();

                    if (rs.getInt(1) >= capacity) {
                        System.out.println("Sorry, this event is full.");
                        return;
                    }
                }
            }

            // 4. Register the student
            try (PreparedStatement ps =
                         connection.prepareStatement(insertRegistration)) {

                ps.setInt(1, studentId);
                ps.setInt(2, eventId);

                ps.executeUpdate();

                System.out.println("Registration successful!");
            }

        } catch (SQLException e) {
            if ("23000".equals(e.getSQLState())) {
                System.out.println(
                        "This student may already be registered for this event.");
            } else {
                System.out.println("Registration failed.");
                e.printStackTrace();
            }
        }
    }

public static void viewAllRegistrations() {

    String sql =
        "SELECT r.registration_id, s.student_id, s.name, s.email, " +
        "e.event_id, e.event_name, r.registration_date " +
        "FROM Registration r " +
        "JOIN Student s ON r.student_id = s.student_id " +
        "JOIN Event e ON r.event_id = e.event_id " +
        "ORDER BY r.registration_date DESC";

    try (java.sql.Connection connection =
                 DBConnection.getConnection();
         java.sql.PreparedStatement ps =
                 connection.prepareStatement(sql);
         java.sql.ResultSet rs = ps.executeQuery()) {

        System.out.println("\n===== STUDENT REGISTRATIONS =====");

        boolean found = false;

        while (rs.next()) {
            found = true;

            System.out.println("Registration ID: "
                    + rs.getInt("registration_id"));
            System.out.println("Student ID: "
                    + rs.getInt("student_id"));
            System.out.println("Student Name: "
                    + rs.getString("name"));
            System.out.println("Email: "
                    + rs.getString("email"));
            System.out.println("Event: "
                    + rs.getString("event_name"));
            System.out.println("Registration Date: "
                    + rs.getTimestamp("registration_date"));
            System.out.println("--------------------------------");
        }

        if (!found) {
            System.out.println("No registrations found.");
        }

    } catch (java.sql.SQLException e) {
        System.out.println("Unable to retrieve registrations.");
        e.printStackTrace();
    }
}
public static void viewMyRegistrations(int studentId) {
    String sql = "SELECT r.registration_id, e.event_name, " +
                 "e.event_date, e.venue, r.registration_date " +
                 "FROM Registration r " +
                 "JOIN Event e ON r.event_id = e.event_id " +
                 "WHERE r.student_id = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, studentId);

        try (ResultSet rs = ps.executeQuery()) {
            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.println("\nRegistration ID: "
                        + rs.getInt("registration_id"));
                System.out.println("Event: "
                        + rs.getString("event_name"));
                System.out.println("Date: "
                        + rs.getDate("event_date"));
                System.out.println("Venue: "
                        + rs.getString("venue"));
                System.out.println("Registered On: "
                        + rs.getTimestamp("registration_date"));
            }

            if (!found) {
                System.out.println("You have not registered for any events.");
            }
        }

    } catch (SQLException e) {
        System.out.println("Error viewing registrations: " + e.getMessage());
    }
}
}

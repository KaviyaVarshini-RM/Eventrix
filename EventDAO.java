
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EventDAO {

    public static void viewAllEvents() {

        String sql = "SELECT * FROM Event";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement =
                    connection.prepareStatement(sql);
            ResultSet result = statement.executeQuery()
        ) {
            System.out.println("\n===== UPCOMING COLLEGE EVENTS =====");

            boolean found = false;

            while (result.next()) {
                found = true;

                System.out.println("Event ID: "
                        + result.getInt("event_id"));

                System.out.println("Event Name: "
                        + result.getString("event_name"));

                System.out.println("Description: "
                        + result.getString("description"));

                System.out.println("Date: "
                        + result.getDate("event_date"));

                System.out.println("Venue: "
                        + result.getString("venue"));

                System.out.println("Capacity: "
                        + result.getInt("capacity"));

                System.out.println("--------------------------------");
            }

            if (!found) {
                System.out.println("No events available.");
            }

        } catch (SQLException e) {
            System.out.println("Unable to retrieve events.");
            e.printStackTrace();
        }
    }
}


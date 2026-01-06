package student;
import util.DBConnection;
import java.sql.*;
public class RegistrationDAO {
    public static void viewCourses() {
        String sql = "SELECT * FROM courses";
        try (Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\n--- Available Courses ---");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("course_id") + "  " + rs.getString("course_name"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

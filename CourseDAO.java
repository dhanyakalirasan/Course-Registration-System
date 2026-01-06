package admin;
import java.sql.*;
import util.DBConnection;
public class CourseDAO {
    public static void addCourse(int cid, String cname) {
        String sql = "INSERT INTO courses VALUES (?, ?)";
        try (Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, cid);
            ps.setString(2, cname);
            ps.executeUpdate();
            System.out.println("✅ Course added successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void viewCourses() {
        String sql = "SELECT * FROM courses";
        try (Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\n--- Course List ---");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("course_id") + "  " + rs.getString("course_name"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



package admin;
import util.DBConnection;
import java.sql.*;
public class StudentDAO {
    public static void addStudent(int sid, String sname) {
        String sql = "INSERT INTO students VALUES (?, ?)";
        try (Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, sid);
            ps.setString(2, sname);
            ps.executeUpdate();
            System.out.println("✅ Student added");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void viewStudents() {
        String sql = "SELECT * FROM students";
        try (Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\n--- Student List ---");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("student_id") + "  " + rs.getString("student_name"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

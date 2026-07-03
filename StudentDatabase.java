import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDatabase {

    // Add Student
    public static boolean addStudent(String name,
                                     String course,
                                     String contact) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO students(name,course,contact) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, course);
            ps.setString(3, contact);

            ps.executeUpdate();

            ps.close();
            con.close();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;

        }

    }

    // Search Student
    public static ResultSet searchStudent(String student) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM students WHERE name=? OR student_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, student);

            try {

                ps.setInt(2, Integer.parseInt(student));

            } catch (Exception e) {

                ps.setInt(2, 0);

            }

            return ps.executeQuery();

        } catch (Exception e) {

            e.printStackTrace();
            return null;

        }

    }

}
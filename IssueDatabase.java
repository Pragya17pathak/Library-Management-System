import java.sql.Connection;
import java.sql.PreparedStatement;

public class IssueDatabase {

    public static boolean issueBook(int studentId,
                                    int bookId,
                                    String issueDate) {

        try {

            Connection con = DBConnection.getConnection();

            // Insert into issued_books
            String sql = "INSERT INTO issued_books(student_id,book_id,issue_date) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, studentId);
            ps.setInt(2, bookId);
            ps.setString(3, issueDate);

            ps.executeUpdate();

            // Reduce available books
            String sql2 = "UPDATE books SET available = available - 1 WHERE book_id=?";

            PreparedStatement ps2 = con.prepareStatement(sql2);

            ps2.setInt(1, bookId);

            ps2.executeUpdate();

            ps.close();
            ps2.close();
            con.close();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;

        }

    }

}
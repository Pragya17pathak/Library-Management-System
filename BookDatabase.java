import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.JOptionPane;

public class BookDatabase {

    // Add Book
    public static boolean addBook(String title,
                                  String author,
                                  String category,
                                  int quantity) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO books(title,author,category,quantity,available) VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, title);
            ps.setString(2, author);
            ps.setString(3, category);
            ps.setInt(4, quantity);
            ps.setInt(5, quantity);

            ps.executeUpdate();

            ps.close();
            con.close();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;

        }

    }

    // Search Book
    public static ResultSet searchBook(String book) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM books WHERE title=? OR book_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, book);

            try {

                ps.setInt(2, Integer.parseInt(book));

            } catch (Exception e) {

                ps.setInt(2, 0);

            }

            return ps.executeQuery();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null, e.toString());
            e.printStackTrace();
            return null;

        }

    }

}
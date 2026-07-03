import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DashboardDatabase {

    public static int getTotalBooks() {

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement("SELECT COUNT(*) FROM books");

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                return rs.getInt(1);

            }

        } catch(Exception e){

            e.printStackTrace();

        }

        return 0;

    }

    public static int getTotalStudents() {

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement("SELECT COUNT(*) FROM students");

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                return rs.getInt(1);

            }

        } catch(Exception e){

            e.printStackTrace();

        }

        return 0;

    }

    public static int getIssuedBooks() {

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement("SELECT COUNT(*) FROM issued_books");

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                return rs.getInt(1);

            }

        } catch(Exception e){

            e.printStackTrace();

        }

        return 0;

    }

    public static int getAvailableBooks() {

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement("SELECT SUM(available) FROM books");

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                return rs.getInt(1);

            }

        } catch(Exception e){

            e.printStackTrace();

        }

        return 0;

    }

}
import java.io.File;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class ReturnDatabase {

    public static boolean returnBook(int issueId,
                                     int bookId,
                                     String returnDate) {

        try {

            Connection con = DBConnection.getConnection();

            // Get Issue Date
            String sql1 = "SELECT issue_date FROM issued_books WHERE issue_id=?";

            PreparedStatement ps1 = con.prepareStatement(sql1);
            ps1.setInt(1, issueId);

            ResultSet rs = ps1.executeQuery();

            if (!rs.next()) {

                ps1.close();
                con.close();
                return false;

            }

            // Convert dates
            LocalDate issue = LocalDate.parse(rs.getString("issue_date"));
            LocalDate returned = LocalDate.parse(returnDate);

            long days = ChronoUnit.DAYS.between(issue, returned);

            if (days < 0) {
                days = 0;
            }

            
            // Call C++ Fine.exe
            
            double fine = 0;

            ProcessBuilder pb = new ProcessBuilder("Fine.exe");
            pb.directory(new File("."));   // Current project folder

            Process process = pb.start();

            PrintWriter writer = new PrintWriter(process.getOutputStream());

            writer.println(days);
            writer.flush();
            writer.close();

            Scanner scanner = new Scanner(process.getInputStream());

            if (scanner.hasNextDouble()) {

                fine = scanner.nextDouble();

            }

            scanner.close();

            process.waitFor();

            
            // Update issued_books
            
            
            String sql2 =
                    "UPDATE issued_books SET return_date=?, fine=? WHERE issue_id=?";

            PreparedStatement ps2 = con.prepareStatement(sql2);

            ps2.setString(1, returnDate);
            ps2.setDouble(2, fine);
            ps2.setInt(3, issueId);

            ps2.executeUpdate();

            
            // Increase available books
            
            String sql3 =
                    "UPDATE books SET available = available + 1 WHERE book_id=?";

            PreparedStatement ps3 = con.prepareStatement(sql3);

            ps3.setInt(1, bookId);

            ps3.executeUpdate();

            ps1.close();
            ps2.close();
            ps3.close();
            con.close();

            return true;

        }
        catch (Exception e) {

            e.printStackTrace();
            return false;

        }

    }

}
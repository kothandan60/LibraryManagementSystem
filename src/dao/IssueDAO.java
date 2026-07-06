package dao;
import database.DBConnection;
import database.DBConnection;
import java.sql.*;
import java.util.Scanner;

public class IssueDAO {

    Scanner sc = new Scanner(System.in);

    // Issue Book
    public void issueBook() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Student ID: ");
            int sid = sc.nextInt();

            System.out.print("Book ID: ");
            int bid = sc.nextInt();

            String sql = "INSERT INTO issued_books(student_id,book_id,issue_date,status) VALUES(?,?,CURDATE(),'Issued')";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, sid);
            ps.setInt(2, bid);

            ps.executeUpdate();

            PreparedStatement update = con.prepareStatement(
                    "UPDATE books SET quantity=quantity-1 WHERE book_id=?");

            update.setInt(1, bid);

            update.executeUpdate();

            System.out.println("Book Issued Successfully");

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    // Return Book
    public void returnBook() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Issue ID: ");

            int issueId = sc.nextInt();

            String sql = "UPDATE issued_books SET return_date=CURDATE(), status='Returned' WHERE issue_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, issueId);

            ps.executeUpdate();

            String q = "UPDATE books b JOIN issued_books i ON b.book_id=i.book_id "
                    + "SET b.quantity=b.quantity+1 WHERE i.issue_id=?";

            PreparedStatement ps2 = con.prepareStatement(q);

            ps2.setInt(1, issueId);

            ps2.executeUpdate();

            System.out.println("Book Returned Successfully");

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    // View Issued Books
    public void viewIssuedBooks() {

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM issued_books");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("issue_id") + " " +
                        rs.getInt("student_id") + " " +
                        rs.getInt("book_id") + " " +
                        rs.getDate("issue_date") + " " +
                        rs.getDate("return_date") + " " +
                        rs.getString("status"));

            }

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}
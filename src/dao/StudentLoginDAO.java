package dao;

import database.DBConnection;
import java.sql.*;
import java.util.Scanner;

public class StudentLoginDAO {

    Scanner sc = new Scanner(System.in);

    // Store logged-in student's ID
    private int studentId;

    // Student Login
    public boolean login() {

        boolean success = false;

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Username: ");
            String username = sc.next();

            System.out.print("Password: ");
            String password = sc.next();

            String sql = "SELECT * FROM student_login WHERE username=? AND password=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                studentId = rs.getInt("student_id");

                System.out.println("\nStudent Login Successful!");
                success = true;

            } else {

                System.out.println("\nInvalid Username or Password!");

            }

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return success;
    }

    // View My Issued Books
    public void viewMyIssuedBooks() {

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                    "SELECT b.title, i.issue_date, i.return_date, i.status " +
                    "FROM issued_books i " +
                    "JOIN books b ON i.book_id = b.book_id " +
                    "WHERE i.student_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            System.out.println("\n----------------------------------------------------------------------------");
            System.out.printf("%-25s %-15s %-15s %-10s%n",
                    "Book Title",
                    "Issue Date",
                    "Return Date",
                    "Status");
            System.out.println("----------------------------------------------------------------------------");

            while (rs.next()) {

                found = true;

                System.out.printf("%-25s %-15s %-15s %-10s%n",
                        rs.getString("title"),
                        rs.getDate("issue_date"),
                        rs.getDate("return_date"),
                        rs.getString("status"));
            }

            if (!found) {
                System.out.println("No books issued.");
            }

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }
    }

}
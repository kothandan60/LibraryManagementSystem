package dao;
import database.DBConnection;
import database.DBConnection;
import java.sql.*;
import java.util.Scanner;

public class StudentDAO {

    Scanner sc = new Scanner(System.in);

    // Add Student
   public void addStudent() {

    Scanner sc = new Scanner(System.in);

    Connection con = null;

    try {

        con = DBConnection.getConnection();

        // Start Transaction
        con.setAutoCommit(false);

        System.out.println("\n========== ADD STUDENT ==========");

        sc.nextLine(); // Clear Buffer

        System.out.print("Enter Student Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Department   : ");
        String department = sc.nextLine();

        System.out.print("Enter Phone Number : ");
        String phone = sc.nextLine();

        // Insert into students table
        String sql = "INSERT INTO students(name, department, phone) VALUES(?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        ps.setString(1, name);
        ps.setString(2, department);
        ps.setString(3, phone);

        ps.executeUpdate();

        // Get Generated Student ID
        ResultSet rs = ps.getGeneratedKeys();

        int studentId = 0;

        if (rs.next()) {
            studentId = rs.getInt(1);
        }

        System.out.println("\n===== CREATE STUDENT LOGIN =====");

        System.out.print("Enter Username : ");
        String username = sc.next();

        System.out.print("Enter Password : ");
        String password = sc.next();

        // Insert into student_login table
        String loginSql = "INSERT INTO student_login(student_id, username, password) VALUES(?,?,?)";

        PreparedStatement ps2 = con.prepareStatement(loginSql);

        ps2.setInt(1, studentId);
        ps2.setString(2, username);
        ps2.setString(3, password);

        ps2.executeUpdate();

        // Commit Transaction
        con.commit();

        System.out.println("\n========================================");
        System.out.println("Student Added Successfully!");
        System.out.println("Student Login Created Successfully!");
        System.out.println("========================================");

    } catch (Exception e) {

        try {

            if (con != null)
                con.rollback();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        e.printStackTrace();

    } finally {

        try {

            if (con != null) {
                con.setAutoCommit(true);
                con.close();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }
}

       
    

    // View Students
    // View All Students
public void viewStudents() {

    try {
        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM students";

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        System.out.println("\n---------------------------------------------------------------------");
        System.out.printf("%-12s %-20s %-15s %-15s%n",
                "Student ID", "Student Name", "Department", "Phone");
        System.out.println("---------------------------------------------------------------------");

        while (rs.next()) {

            System.out.printf("%-12d %-20s %-15s %-15s%n",
                    rs.getInt("student_id"),
                    rs.getString("name"),
                    rs.getString("department"),
                    rs.getString("phone"));
        }

        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    
       

    

    // Update Student Phone
    public void updateStudent() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter New Phone: ");
            String phone = sc.nextLine();

            String sql = "UPDATE students SET phone=? WHERE student_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, phone);
            ps.setInt(2, id);

            ps.executeUpdate();

            System.out.println("Student Updated!");

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    // Delete Student
    public void deleteStudent() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Student ID: ");

            int id = sc.nextInt();

            String sql = "DELETE FROM students WHERE student_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Student Deleted!");

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}
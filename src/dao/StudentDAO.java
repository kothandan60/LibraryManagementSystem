package dao;
import database.DBConnection;
import database.DBConnection;
import java.sql.*;
import java.util.Scanner;

public class StudentDAO {

    Scanner sc = new Scanner(System.in);

    // Add Student
    public void addStudent() {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO students(name,department,phone) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            sc.nextLine();

            System.out.print("Enter Student Name: ");
            ps.setString(1, sc.nextLine());

            System.out.print("Enter Department: ");
            ps.setString(2, sc.nextLine());

            System.out.print("Enter Phone: ");
            ps.setString(3, sc.nextLine());

            ps.executeUpdate();

            System.out.println("Student Added Successfully!");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // View Students
    public void viewStudents() {

        try {
            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM students");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("student_id") + " " +
                        rs.getString("name") + " " +
                        rs.getString("department") + " " +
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
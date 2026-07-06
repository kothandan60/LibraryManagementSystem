package dao;
import database.DBConnection;
import database.DBConnection;
import java.sql.*;
import java.util.Scanner;

public class AdminDAO {

    Scanner sc = new Scanner(System.in);

    public boolean login() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Username: ");
            String username = sc.nextLine();

            System.out.print("Password: ");
            String password = sc.nextLine();

            String sql = "SELECT * FROM admin WHERE username=? AND password=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Login Successful");

                return true;

            }

            System.out.println("Invalid Username or Password");

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;

    }

}
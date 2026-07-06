package dao;
import database.DBConnection;
import database.DBConnection;
import java.sql.*;
import java.util.Scanner;

public class BookDAO {

    Scanner sc = new Scanner(System.in);

    // Add Book
    
           // Add Book
public void addBook() {

    try {
        Connection con = DBConnection.getConnection();

        String sql = "INSERT INTO books(title,author,category,price,quantity) VALUES(?,?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);

        sc.nextLine(); // Clear buffer

        System.out.print("Enter Title: ");
        ps.setString(1, sc.nextLine());

        System.out.print("Enter Author: ");
        ps.setString(2, sc.nextLine());

        System.out.print("Enter Category: ");
        ps.setString(3, sc.nextLine());

        // Price
        System.out.print("Enter Price: ");
        double price = Math.abs(sc.nextDouble());   // Converts -10 to 10
        ps.setDouble(4, price);

        // Quantity
        System.out.print("Enter Quantity: ");
        int quantity = Math.abs(sc.nextInt());      // Converts -5 to 5
        ps.setInt(5, quantity);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Book Added Successfully!");
        }

        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }
}

    // View All Books
    public void viewBooks() {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM books";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n---------------------------------------------------------------");
            System.out.printf("%-5s %-20s %-15s %-15s %-10s %-10s%n",
                    "ID", "Title", "Author", "Category", "Price", "Qty");
            System.out.println("---------------------------------------------------------------");

            while (rs.next()) {

                System.out.printf("%-5d %-20s %-15s %-15s %-10.2f %-10d%n",
                        rs.getInt("book_id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("category"),
                        rs.getDouble("price"),
                        rs.getInt("quantity"));

            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Update Book Quantity
    public void updateBook() {

        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Book ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Quantity: ");
            int qty = sc.nextInt();

            String sql = "UPDATE books SET quantity=? WHERE book_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, qty);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book Updated Successfully!");
            } else {
                System.out.println("Book Not Found!");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete Book
    public void deleteBook() {

        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Book ID: ");
            int id = sc.nextInt();

            String sql = "DELETE FROM books WHERE book_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book Deleted Successfully!");
            } else {
                System.out.println("Book Not Found!");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Search Book by Title
    public void searchBook() {

        try {
            Connection con = DBConnection.getConnection();

            sc.nextLine(); // Clear buffer

            System.out.print("Enter Book Title: ");
            String title = sc.nextLine();

            String sql = "SELECT * FROM books WHERE title LIKE ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "%" + title + "%");

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("----------------------------------");
                System.out.println("Book ID   : " + rs.getInt("book_id"));
                System.out.println("Title     : " + rs.getString("title"));
                System.out.println("Author    : " + rs.getString("author"));
                System.out.println("Category  : " + rs.getString("category"));
                System.out.println("Price     : " + rs.getDouble("price"));
                System.out.println("Quantity  : " + rs.getInt("quantity"));
                System.out.println("----------------------------------");

            }

            if (!found) {
                System.out.println("Book Not Found!");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void libraryReport() {

    try {

        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();

        ResultSet rs;

        rs = st.executeQuery("SELECT COUNT(*) FROM books");
        rs.next();
        int totalBooks = rs.getInt(1);

        rs = st.executeQuery("SELECT SUM(quantity) FROM books");
        rs.next();
        int totalCopies = rs.getInt(1);

        rs = st.executeQuery("SELECT COUNT(*) FROM students");
        rs.next();
        int totalStudents = rs.getInt(1);

        rs = st.executeQuery("SELECT COUNT(*) FROM issued_books WHERE status='Issued'");
        rs.next();
        int issuedBooks = rs.getInt(1);

        rs = st.executeQuery("SELECT COUNT(*) FROM issued_books WHERE status='Returned'");
        rs.next();
        int returnedBooks = rs.getInt(1);

        rs = st.executeQuery("SELECT SUM(price * quantity) FROM books");
        rs.next();
        double totalValue = rs.getDouble(1);

        System.out.println("\n==================================================");
        System.out.println("              LIBRARY REPORT");
        System.out.println("==================================================");
        System.out.printf("%-30s : %d%n", "Total Book Titles", totalBooks);
        System.out.printf("%-30s : %d%n", "Total Book Copies", totalCopies);
        System.out.printf("%-30s : %d%n", "Total Students", totalStudents);
        System.out.printf("%-30s : %d%n", "Books Currently Issued", issuedBooks);
        System.out.printf("%-30s : %d%n", "Books Returned", returnedBooks);
        System.out.printf("%-30s : %.2f%n", "Total Library Value", totalValue);
        System.out.println("==================================================");

        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }
}

}
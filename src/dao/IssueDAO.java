package dao;
import database.DBConnection;
import database.DBConnection;
import java.sql.*;
import java.util.Scanner;

public class IssueDAO {

    Scanner sc = new Scanner(System.in);

    // Issue Book
    // Issue Book
public void issueBook() {

    Connection con = null;

    try {

        con = DBConnection.getConnection();
        con.setAutoCommit(false);

        // ================= Available Books =================

        String bookSql = "SELECT * FROM books WHERE quantity > 0";

        PreparedStatement bookPs = con.prepareStatement(bookSql);
        ResultSet bookRs = bookPs.executeQuery();

        boolean found = false;

        System.out.println("\n================ AVAILABLE BOOKS ================\n");

        System.out.println("--------------------------------------------------------------------------------------------");
        System.out.printf("%-8s %-25s %-20s %-15s %-10s %-8s%n",
                "Book ID", "Title", "Author", "Category", "Price", "Qty");
        System.out.println("--------------------------------------------------------------------------------------------");

        while (bookRs.next()) {

            found = true;

            System.out.printf("%-8d %-25s %-20s %-15s %-10.2f %-8d%n",
                    bookRs.getInt("book_id"),
                    bookRs.getString("title"),
                    bookRs.getString("author"),
                    bookRs.getString("category"),
                    bookRs.getDouble("price"),
                    bookRs.getInt("quantity"));
        }

        if (!found) {

            System.out.println("No Books Available.");

            con.close();
            return;
        }

        System.out.println("--------------------------------------------------------------------------------------------");

        // ================= Select Book =================

        System.out.print("\nEnter Book ID : ");
        int bookId = sc.nextInt();

        String checkBook = "SELECT * FROM books WHERE book_id=? AND quantity>0";

        PreparedStatement psBook = con.prepareStatement(checkBook);

        psBook.setInt(1, bookId);

        ResultSet rsBook = psBook.executeQuery();

        if (!rsBook.next()) {

            System.out.println("Invalid Book ID!");

            con.close();
            return;
        }

        System.out.println("\nSelected Book");
        System.out.println("---------------------------------------------");
        System.out.println("Book ID   : " + rsBook.getInt("book_id"));
        System.out.println("Title     : " + rsBook.getString("title"));
        System.out.println("Author    : " + rsBook.getString("author"));
        System.out.println("Category  : " + rsBook.getString("category"));
        System.out.println("Price     : " + rsBook.getDouble("price"));
        System.out.println("Quantity  : " + rsBook.getInt("quantity"));
        System.out.println("---------------------------------------------");

        // ================= Students =================

        String stuSql = "SELECT * FROM students";

        PreparedStatement stuPs = con.prepareStatement(stuSql);

        ResultSet stuRs = stuPs.executeQuery();

        System.out.println("\n================ STUDENTS ================\n");

        System.out.println("--------------------------------------------------------------------------");
        System.out.printf("%-10s %-20s %-15s %-15s%n",
                "StudentID", "Name", "Department", "Phone");
        System.out.println("--------------------------------------------------------------------------");

        while (stuRs.next()) {

            System.out.printf("%-10d %-20s %-15s %-15s%n",
                    stuRs.getInt("student_id"),
                    stuRs.getString("name"),
                    stuRs.getString("department"),
                    stuRs.getString("phone"));
        }

        System.out.println("--------------------------------------------------------------------------");

        // ================= Select Student =================

        System.out.print("\nEnter Student ID : ");
        int studentId = sc.nextInt();

        String checkStudent = "SELECT * FROM students WHERE student_id=?";

        PreparedStatement psStudent = con.prepareStatement(checkStudent);

        psStudent.setInt(1, studentId);

        ResultSet rsStudent = psStudent.executeQuery();

        if (!rsStudent.next()) {

            System.out.println("Invalid Student ID!");

            con.close();
            return;
        }

        System.out.println("\nSelected Student");
        System.out.println("--------------------------------");
        System.out.println("Student ID : " + rsStudent.getInt("student_id"));
        System.out.println("Name       : " + rsStudent.getString("name"));
        System.out.println("Department : " + rsStudent.getString("department"));
        System.out.println("Phone      : " + rsStudent.getString("phone"));
        System.out.println("--------------------------------");

        // ================= Duplicate Check =================

        String duplicateSql =
                "SELECT * FROM issued_books " +
                "WHERE student_id=? AND book_id=? AND status='Issued'";

        PreparedStatement duplicatePs = con.prepareStatement(duplicateSql);

        duplicatePs.setInt(1, studentId);
        duplicatePs.setInt(2, bookId);

        ResultSet duplicateRs = duplicatePs.executeQuery();

        if (duplicateRs.next()) {

            System.out.println("\nThis student already has this book.");

            con.close();
            return;
        }

        // ================= Confirmation =================

        sc.nextLine();

        System.out.print("\nIssue this book? (Y/N): ");

        String option = sc.nextLine();

        if (!option.equalsIgnoreCase("Y")) {

            System.out.println("Issue Cancelled.");

            con.close();
            return;
        }

        // ================= Insert Issue =================

        String issueSql =
                "INSERT INTO issued_books(student_id,book_id,issue_date,status) " +
                "VALUES(?,?,CURDATE(),'Issued')";

        PreparedStatement issuePs = con.prepareStatement(issueSql);

        issuePs.setInt(1, studentId);
        issuePs.setInt(2, bookId);

        issuePs.executeUpdate();

        // ================= Update Quantity =================

        String updateSql =
                "UPDATE books SET quantity=quantity-1 WHERE book_id=?";

        PreparedStatement updatePs = con.prepareStatement(updateSql);

        updatePs.setInt(1, bookId);

        updatePs.executeUpdate();

        con.commit();

        System.out.println("\n========================================");
        System.out.println("Book Issued Successfully!");
        System.out.println("========================================");

        con.close();

    } catch (Exception e) {

        try {
            if (con != null)
                con.rollback();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        e.printStackTrace();
    }
}
    // Return Book

       

       // Return Book
public void returnBook() {

    Connection con = null;

    try {

        con = DBConnection.getConnection();

        con.setAutoCommit(false);

        // Show only issued books

        String sql =
                "SELECT i.issue_id,s.name,b.title,i.issue_date " +
                "FROM issued_books i " +
                "JOIN students s ON i.student_id=s.student_id " +
                "JOIN books b ON i.book_id=b.book_id " +
                "WHERE i.status='Issued'";

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        boolean found = false;

        System.out.println("\n================ ISSUED BOOKS ================\n");

        System.out.println("--------------------------------------------------------------------------------------");

        System.out.printf("%-10s %-20s %-25s %-15s%n",
                "Issue ID",
                "Student Name",
                "Book Title",
                "Issue Date");

        System.out.println("--------------------------------------------------------------------------------------");

        while(rs.next()){

            found = true;

            System.out.printf("%-10d %-20s %-25s %-15s%n",

                    rs.getInt("issue_id"),
                    rs.getString("name"),
                    rs.getString("title"),
                    rs.getDate("issue_date"));

        }

        System.out.println("--------------------------------------------------------------------------------------");

        if(!found){

            System.out.println("No Books Pending Return.");

            con.close();

            return;
        }

        System.out.print("\nEnter Issue ID : ");

        int issueId=sc.nextInt();

        String detailsSql=

                "SELECT i.issue_id,i.book_id,s.name,b.title," +
                "i.issue_date,i.status " +
                "FROM issued_books i " +
                "JOIN students s ON i.student_id=s.student_id " +
                "JOIN books b ON i.book_id=b.book_id " +
                "WHERE i.issue_id=? AND i.status='Issued'";

        PreparedStatement detailsPs=
                con.prepareStatement(detailsSql);

        detailsPs.setInt(1,issueId);

        ResultSet detailsRs=
                detailsPs.executeQuery();

        if(!detailsRs.next()){

            System.out.println("Invalid Issue ID.");

            con.close();

            return;
        }

        int bookId=detailsRs.getInt("book_id");

        System.out.println("\nSelected Record");

        System.out.println("--------------------------------------------");

        System.out.println("Issue ID     : "+detailsRs.getInt("issue_id"));
        System.out.println("Student Name : "+detailsRs.getString("name"));
        System.out.println("Book Title   : "+detailsRs.getString("title"));
        System.out.println("Issue Date   : "+detailsRs.getDate("issue_date"));
        System.out.println("Status       : "+detailsRs.getString("status"));

        System.out.println("--------------------------------------------");

        sc.nextLine();

        System.out.print("\nReturn this book? (Y/N): ");

        String option=sc.nextLine();

        if(!option.equalsIgnoreCase("Y")){

            System.out.println("Return Cancelled.");

            con.close();

            return;
        }

        // Update issued_books

        String updateIssue=

                "UPDATE issued_books " +
                "SET return_date=CURDATE(),status='Returned' " +
                "WHERE issue_id=?";

        PreparedStatement updatePs=
                con.prepareStatement(updateIssue);

        updatePs.setInt(1,issueId);

        updatePs.executeUpdate();

        // Increase quantity

        String updateBook=

                "UPDATE books " +
                "SET quantity=quantity+1 " +
                "WHERE book_id=?";

        PreparedStatement bookPs=
                con.prepareStatement(updateBook);

        bookPs.setInt(1,bookId);

        bookPs.executeUpdate();

        con.commit();

        System.out.println("\n=======================================");
        System.out.println("Book Returned Successfully!");
        System.out.println("=======================================");

        con.close();

    }

    catch(Exception e){

        try{

            if(con!=null)
                con.rollback();

        }catch(Exception ex){

            ex.printStackTrace();

        }

        e.printStackTrace();

    }

}
        

    // View Issued Books
  // View All Issued Books
public void viewIssuedBooks() {

    try {

        Connection con = DBConnection.getConnection();

        String sql =
                "SELECT i.issue_id, s.name, b.title, " +
                "i.issue_date, i.return_date, i.status " +
                "FROM issued_books i " +
                "JOIN students s ON i.student_id = s.student_id " +
                "JOIN books b ON i.book_id = b.book_id " +
                "ORDER BY i.issue_id";

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        boolean found = false;

        System.out.println("\n================ LIBRARY ISSUE HISTORY ================\n");

        System.out.println("-----------------------------------------------------------------------------------------------------");

        System.out.printf("%-10s %-20s %-25s %-15s %-15s %-12s%n",
                "Issue ID",
                "Student Name",
                "Book Title",
                "Issue Date",
                "Return Date",
                "Status");

        System.out.println("-----------------------------------------------------------------------------------------------------");

        while(rs.next()){

            found = true;

            System.out.printf("%-10d %-20s %-25s %-15s %-15s %-12s%n",

                    rs.getInt("issue_id"),
                    rs.getString("name"),
                    rs.getString("title"),
                    rs.getDate("issue_date"),
                    rs.getDate("return_date"),
                    rs.getString("status"));

        }

        if(!found){

            System.out.println("No Issued Books Found.");

        }

        System.out.println("-----------------------------------------------------------------------------------------------------");

        con.close();

    }

    catch(Exception e){

        e.printStackTrace();

    }

}

}
import java.util.Scanner;

import dao.AdminDAO;
import dao.BookDAO;
import dao.StudentDAO;
import dao.IssueDAO;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AdminDAO admin = new AdminDAO();
        BookDAO book = new BookDAO();
        StudentDAO student = new StudentDAO();
        IssueDAO issue = new IssueDAO();

        System.out.println("=================================");
        System.out.println("   LIBRARY MANAGEMENT SYSTEM");
        System.out.println("=================================");

        // Admin Login
        
        if (!admin.login()) {
            System.out.println("Login Failed!");
            return;
        }

        int choice;

        do {

            System.out.println("\n========== MENU ==========");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Update Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Search Book");
            System.out.println("6. Add Student");
            System.out.println("7. View Students");
            System.out.println("8. Update Student");
            System.out.println("9. Delete Student");
            System.out.println("10. Issue Book");
            System.out.println("11. Return Book");
            System.out.println("12. View Issued Books");
            System.out.println("13. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    book.addBook();
                    break;

                case 2:
                    book.viewBooks();
                    break;

                case 3:
                    book.updateBook();
                    break;

                case 4:
                    book.deleteBook();
                    break;

                case 5:
                    book.searchBook();
                    break;

                case 6:
                    student.addStudent();
                    break;

                case 7:
                    student.viewStudents();
                    break;

                case 8:
                    student.updateStudent();
                    break;

                case 9:
                    student.deleteStudent();
                    break;

                case 10:
                    issue.issueBook();
                    break;

                case 11:
                    issue.returnBook();
                    break;

                case 12:
                    issue.viewIssuedBooks();
                    break;

                case 13:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 13);

        sc.close();
    }
}
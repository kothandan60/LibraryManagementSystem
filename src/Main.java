import java.util.Scanner;

import dao.AdminDAO;
import dao.BookDAO;
import dao.StudentDAO;
import dao.IssueDAO;
import dao.StudentLoginDAO;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AdminDAO admin = new AdminDAO();
        StudentLoginDAO studentLogin = new StudentLoginDAO();

        BookDAO book = new BookDAO();
        StudentDAO student = new StudentDAO();
        IssueDAO issue = new IssueDAO();

        while (true) {

            System.out.println("\n======================================");
            System.out.println("      LIBRARY MANAGEMENT SYSTEM");
            System.out.println("======================================");
            System.out.println("1. Admin Login");
            System.out.println("2. Student Login");
            System.out.println("3. Exit");
            System.out.println("======================================");

            System.out.print("Enter Choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid Input!");
                sc.next();
                continue;
            }

            int loginChoice = sc.nextInt();

            switch (loginChoice) {

                case 1:

                    if (!admin.login()) {
                        System.out.println("Login Failed!");
                        break;
                    }

                  int choice = 0;

                    do {

                        System.out.println("\n============== ADMIN MENU ==============");
                        System.out.println("1.  Add Book");
                        System.out.println("2.  View Books");
                        System.out.println("3.  Update Book");
                        System.out.println("4.  Delete Book");
                        System.out.println("5.  Search Book");
                        System.out.println("6.  Add Student");
                        System.out.println("7.  View Students");
                        System.out.println("8.  Update Student");
                        System.out.println("9.  Delete Student");
                        System.out.println("10. Issue Book");
                        System.out.println("11. Return Book");
                        System.out.println("12. View Issued Books");
                        System.out.println("13. Library Report");
                        System.out.println("14. Logout");
                        System.out.println("========================================");

                        System.out.print("Enter Choice: ");

                        if (!sc.hasNextInt()) {
                            System.out.println("Invalid Input!");
                            sc.next();
                            continue;
                        }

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
                                book.libraryReport();
                                break;

                            case 14:
                                System.out.println("Admin Logged Out Successfully.");
                                break;

                            default:
                                System.out.println("Invalid Choice!");
                        }

                    } while (choice != 14);

                    break;

                case 2:

                    if (!studentLogin.login()) {
                        System.out.println("Login Failed!");
                        break;
                    }

                    int studentChoice = 0;

                    do {

                        System.out.println("\n============= STUDENT MENU =============");
                        System.out.println("1. View Books");
                        System.out.println("2. Search Book");
                        System.out.println("3. View My Issued Books");
                        System.out.println("4. Logout");
                        System.out.println("========================================");

                        System.out.print("Enter Choice: ");

                        if (!sc.hasNextInt()) {
                            System.out.println("Invalid Input!");
                            sc.next();
                            continue;
                        }

                        studentChoice = sc.nextInt();

                        switch (studentChoice) {

                            case 1:
                                book.viewBooks();
                                break;

                            case 2:
                                book.searchBook();
                                break;

                            case 3:
                                studentLogin.viewMyIssuedBooks();
                                break;

                            case 4:
                                System.out.println("Student Logged Out Successfully.");
                                break;

                            default:
                                System.out.println("Invalid Choice!");
                        }

                    } while (studentChoice != 4);

                    break;

                case 3:
                    System.out.println("Thank You for using Library Management System!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");

            }
        }
    }
}
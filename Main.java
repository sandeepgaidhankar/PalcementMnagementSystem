import java.sql.Connection;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Connection con = DBUtil.getConnection();

        if (con == null) {
            System.out.println("Unable to start project.");
            return;
        }

        Scanner sc = new Scanner(System.in);
        StudentDAO studentDAO = new StudentDAO();
        CompanyDAO companyDAO = new CompanyDAO();
        ApplicationDAO applicationDAO = new ApplicationDAO();

        int choice;

        do {
            System.out.println("\n===== PLACEMENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Register Student");
            System.out.println("2. View Students");
            System.out.println("3. Add Company");
            System.out.println("4. View Companies");
            System.out.println("5. Apply for Company");
            System.out.println("6. View Applications");
            System.out.println("7. Update Application Status");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> studentDAO.registerStudent();
                case 2 -> studentDAO.viewStudents();
                case 3 -> companyDAO.addCompany();
                case 4 -> companyDAO.viewCompanies();
                case 5 -> applicationDAO.applyForCompany();
                case 6 -> applicationDAO.viewApplications();
                case 7 -> applicationDAO.updateApplicationStatus();
                case 8 -> System.out.println("Thank You!");
                default -> System.out.println("Invalid Choice!");
            }

        } while (choice != 8);
    }
}
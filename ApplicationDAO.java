import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class ApplicationDAO {

    Scanner sc = new Scanner(System.in);

    public void applyForCompany() {
        try {
            Connection con = DBUtil.getConnection();

            System.out.print("Enter Student ID: ");
            int studentId = sc.nextInt();

            System.out.print("Enter Company ID: ");
            int companyId = sc.nextInt();

            String query = "INSERT INTO applications(student_id, company_id, status) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, studentId);
            ps.setInt(2, companyId);
            ps.setString(3, "Applied");

            ps.executeUpdate();

            System.out.println("Application submitted successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void viewApplications() {
    try {
        Connection con = DBUtil.getConnection();

        String query =
            "SELECT a.application_id, s.name, c.company_name, a.status " +
            "FROM applications a " +
            "JOIN students s ON a.student_id = s.student_id " +
            "JOIN companies c ON a.company_id = c.company_id";

        java.sql.Statement st = con.createStatement();
        java.sql.ResultSet rs = st.executeQuery(query);

        System.out.println("\n--- Applications ---");

        while (rs.next()) {
            System.out.println(
                rs.getInt("application_id") + " | " +
                rs.getString("name") + " | " +
                rs.getString("company_name") + " | " +
                rs.getString("status")
            );
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}
   public void updateApplicationStatus() {
    try {
        Connection con = DBUtil.getConnection();

        System.out.print("Enter Application ID: ");
        int applicationId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter new status (Applied/Shortlisted/Selected/Rejected): ");
        String status = sc.nextLine();

        String query = "UPDATE applications SET status = ? WHERE application_id = ?";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, status);
        ps.setInt(2, applicationId);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Application status updated successfully!");
        } else {
            System.out.println("Application not found!");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}
}

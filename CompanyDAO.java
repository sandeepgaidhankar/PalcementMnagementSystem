import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class CompanyDAO {

    Scanner sc = new Scanner(System.in);

    public void addCompany() {
        try {
            Connection con = DBUtil.getConnection();

            System.out.print("Enter company name: ");
            String companyName = sc.nextLine();

            System.out.print("Enter job role: ");
            String role = sc.nextLine();

            System.out.print("Enter package in LPA: ");
            double packageLpa = sc.nextDouble();

            String query = "INSERT INTO companies(company_name, role, package_lpa) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, companyName);
            ps.setString(2, role);
            ps.setDouble(3, packageLpa);

            ps.executeUpdate();
            System.out.println("Company added successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewCompanies() {
        try {
            Connection con = DBUtil.getConnection();

            String query = "SELECT * FROM companies";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println("\n--- Company List ---");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("company_id") + " | " +
                    rs.getString("company_name") + " | " +
                    rs.getString("role") + " | Package: " +
                    rs.getDouble("package_lpa") + " LPA"
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
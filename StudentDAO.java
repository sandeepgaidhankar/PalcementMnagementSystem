import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class StudentDAO {

    Scanner sc = new Scanner(System.in);

    public void registerStudent() {
        try {
            Connection con = DBUtil.getConnection();

            if (con == null) {
                System.out.println("Database connection failed.");
                return;
            }

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter department: ");
            String department = sc.nextLine();

            System.out.print("Enter CGPA: ");
            double cgpa = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter email: ");
            String email = sc.nextLine();

            String query = "INSERT INTO students(name, department, cgpa, email) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setString(2, department);
            ps.setDouble(3, cgpa);
            ps.setString(4, email);

            ps.executeUpdate();

            System.out.println("Student registered successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void viewStudents() {
    try {
        Connection con = DBUtil.getConnection();

        if (con == null) {
            System.out.println("Database connection failed.");
            return;
        }

        String query = "SELECT * FROM students";
        java.sql.Statement st = con.createStatement();
        java.sql.ResultSet rs = st.executeQuery(query);

        System.out.println("\n--- Registered Students ---");

        while (rs.next()) {
            System.out.println(
                rs.getInt("student_id") + " | " +
                rs.getString("name") + " | " +
                rs.getString("department") + " | CGPA: " +
                rs.getDouble("cgpa") + " | " +
                rs.getString("email")
            );
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
    }
}

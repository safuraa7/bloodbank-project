import java.sql.*;
import java.util.Scanner;

public class Admin {
    static final String URL = "jdbc:mysql://localhost:3306/bloodbank";
    static final String USER = "root";
    static final String PASS = "BloodBproject";


    public static void  adminlogin()
     {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DriverManager.getConnection(URL,USER,PASS);

            System.out.println("===== ADMIN LOGIN =====");

            System.out.print("Enter Admin Username: ");
            String username = sc.nextLine();

            System.out.print("Enter Admin Password: ");
            String password = sc.nextLine();

            String loginQuery = "SELECT * FROM users WHERE username=? AND password=?";

            PreparedStatement ps = con.prepareStatement(loginQuery);
            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println("Invalid Admin Credentials!");
                return;
            }

            System.out.println("Login Successful!");

            while (true) {

                System.out.println("\n===== ADMIN MENU =====");
                System.out.println("1. View All Donors");
                System.out.println("2. View Blood Stock");
                System.out.println("3. Update Blood Stock");
                System.out.println("4. View Hospitals");
                System.out.println("5. Record Donation");
                System.out.println("6. Exit");

                System.out.print("Enter choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        viewDonors(con);
                        break;

                    case 2:
                        viewBloodStock(con);
                        break;

                    case 3:
                        updateBloodStock(con, sc);
                        break;

                    case 4:
                        viewHospitals(con);
                        break;

                    case 5:
                        recordDonation(con, sc);
                        break;

                    case 6:
                        System.out.println("Exiting Admin Panel...");
                        return;

                    default:
                        System.out.println("Invalid Choice!");
                }
            }

        } catch (Exception e) {
            System.out.println(e);
        }

        sc.close();
    }

    // View all donors
    public static void viewDonors(Connection con) {

        try {

            String query = "SELECT * FROM donors";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println("\n===== DONOR LIST =====");

            while (rs.next()) {

                System.out.println(
                        "Name: " + rs.getString("name") +
                        " | bloodGroup: " + rs.getString("bloodGroup") +
                        " | moble: " + rs.getString("mobile")
                );
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // View Blood Stock
    public static void viewBloodStock(Connection con) {

        try {

            String query = "SELECT * FROM blood_stock";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println("\n===== BLOOD STOCK =====");

            while (rs.next()) {

                System.out.println(
                        "Blood Type: " + rs.getString("blood_type") +
                        " | Units Available: " + rs.getInt("units")
                );
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // Update Blood Stock manually
    public static void updateBloodStock(Connection con, Scanner sc) {

        try {

            System.out.print("Enter Blood Type: ");
            String blood = sc.nextLine();

            System.out.print("Enter Units to Add: ");
            int units = sc.nextInt();
            sc.nextLine();

            String query = "UPDATE blood_stock SET units = units + ? WHERE blood_type=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, units);
            ps.setString(2, blood);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Blood Stock Updated!");
            else
                System.out.println("Blood Type Not Found!");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // View Hospitals (Recipients)
    public static void viewHospitals(Connection con) {

        try {

            String query = "SELECT hospital_name,address,mobile FROM users";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println("\n===== HOSPITAL LIST =====");

            while (rs.next()) {

                System.out.println(
                        "Hospital: " + rs.getString("hospital_name") +
                        " | Address: " + rs.getString("address") +
                        " | mobile: " + rs.getString("mobile")
                );
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // Record Donation
    public static void recordDonation(Connection con, Scanner sc) {

        try {

            System.out.print("Enter Donor mobile Number: ");
            String mobile = sc.nextLine();

            String donorQuery = "SELECT bloodGroup FROM donors WHERE mobile=?";

            PreparedStatement ps = con.prepareStatement(donorQuery);
            ps.setString(1, mobile);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {

                System.out.println("Donor Not Found!");
                return;
            }

            String bloodGroup = rs.getString("bloodGroup");

            System.out.println("Donor Blood Group: " + bloodGroup);

            System.out.print("Enter Units Donated: ");
            int units = sc.nextInt();
            sc.nextLine();

            if (units < 1) {

                System.out.println("Invalid Units!");
                return;
            }

            String updateQuery =
                    "UPDATE blood_stock SET units = units + ? WHERE blood_type=?";

            PreparedStatement update = con.prepareStatement(updateQuery);

            update.setInt(1, units);
            update.setString(2, bloodGroup);

            update.executeUpdate();

            System.out.println("Donation Recorded Successfully!");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
    

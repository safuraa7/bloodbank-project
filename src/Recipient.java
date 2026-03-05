
//         try {

//             System.out.println("\n1. Login");
//             System.out.println("2. Sign Up");
//             System.out.print("Select option: ");
//             int option = sc.nextInt();
//             sc.nextLine();

//             boolean loggedIn = false;
//             String hospitalName = "";

//             // LOGIN
//             if (option == 1) {

//                 System.out.print("Enter Username: ");
//                 String username = sc.nextLine();

//                 System.out.print("Enter Password: ");
//                 String password = sc.nextLine();

//                 String query = "SELECT * FROM users WHERE username=? AND password=?";
//                 PreparedStatement ps = conn.prepareStatement(query);

//                 ps.setString(1, username);
//                 ps.setString(2, password);

//                 ResultSet rs = ps.executeQuery();

//                 if (rs.next()) {
//                     System.out.println("Login Successful!");
//                     hospitalName = rs.getString("hospital_name");
//                     loggedIn = true;
//                 } 
//                 else {
//                     System.out.println("Login Failed! Please Sign Up.");
//                     option = 2;
//                 }
//             }

//             // SIGNUP
//             if (option == 2) {

//                 System.out.println("\n--- SIGN UP ---");

//                 System.out.print("Create Username: ");
//                 String username = sc.nextLine();

//                 System.out.print("Create Password: ");
//                 String password = sc.nextLine();

//                 System.out.print("Enter Hospital Name: ");
//                 hospitalName = sc.nextLine();

//                 System.out.print("Enter Address: ");
//                 String address = sc.nextLine();

//                 System.out.print("Enter Phone Number: ");
//                 String phone = sc.nextLine();

//                 String insert = "INSERT INTO users VALUES(?,?,?,?,?)";

//                 PreparedStatement ps = conn.prepareStatement(insert);

//                 ps.setString(1, username);
//                 ps.setString(2, password);
//                 ps.setString(3, hospitalName);
//                 ps.setString(4, address);
//                 ps.setString(5, phone);

//                 ps.executeUpdate();

//                 System.out.println("Signup Successful!");
//                 loggedIn = true;
//             }

//             // BLOOD REQUEST
//             if (loggedIn) {

//                 System.out.println("\nSelect Blood Type:");
//                 System.out.println("1. O+");
//                 System.out.println("2. O-");
//                 System.out.println("3. A+");
//                 System.out.println("4. A-");
//                 System.out.println("5. B+");
//                 System.out.println("6. B-");
//                 System.out.println("7. AB+");
//                 System.out.println("8. AB-");

//                 System.out.print("Enter choice: ");
//                 int bloodType = sc.nextInt();

//                 System.out.print("Enter units required: ");
//                 int units = sc.nextInt();
//                 sc.nextLine();

//                 System.out.print("Enter required date: ");
//                 String date = sc.nextLine();

//                 System.out.print("Enter required time: ");
//                 String time = sc.nextLine();

//                 System.out.println("\n===== THANK YOU =====");
//                 System.out.println("Hospital: " + hospitalName);
//                 System.out.println("Blood request submitted successfully.");
//             }

//         } 
//         catch (Exception e) {
//             System.out.println(e);
//         }
//     }
// }
    import java.util.Scanner;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;

public class Recipient
{


    static final String URL = "jdbc:mysql://localhost:3306/bloodbank";
    static final String USER = "root";
    static final String PASS = "BloodBproject";

    public static void recipientlogin() {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DriverManager.getConnection(URL, USER, PASS);

            while (true) {

                // System.out.println("\n===== BLOOD BANK SYSTEM =====");
                // System.out.println("1. Donor");
                // System.out.println("2. Admin");
                // System.out.println("3. Recipient");
                // System.out.println("4. Exit");
                // System.out.print("Enter your choice: ");

                // int choice = sc.nextInt();
                // sc.nextLine();

                // if (choice == 3) {

                    System.out.println("\n1. Login");
                    System.out.println("2. Sign Up");
                    System.out.print("Select option: ");
                    int option = sc.nextInt();
                    sc.nextLine();

                    boolean loggedIn = false;
                    String hospitalName = "";

                    if (option == 1) {

                        System.out.print("Enter Username: ");
                        String username = sc.nextLine();

                        System.out.print("Enter Password: ");
                        String password = sc.nextLine();

                        String query = "SELECT * FROM users WHERE username=? AND password=?";
                        PreparedStatement ps = con.prepareStatement(query);

                        ps.setString(1, username);
                        ps.setString(2, password);

                        ResultSet rs = ps.executeQuery();

                        if (rs.next()) {
                            System.out.println("Login Successful!");
                            hospitalName = rs.getString("hospital_name");
                            loggedIn = true;
                        } else {
                            System.out.println("Login Failed! Please Sign Up.");
                            option = 2;
                        }
                    }

                    if (option == 2) {

                        System.out.println("\n--- SIGN UP ---");

                        System.out.print("Create Username: ");
                        String username = sc.nextLine();

                        System.out.print("Create Password: ");
                        String password = sc.nextLine();

                        System.out.print("Enter Hospital Name: ");
                        hospitalName = sc.nextLine();

                        System.out.print("Enter Address: ");
                        String address = sc.nextLine();

                        String phone;

                        while (true) {
                            System.out.print("Enter Phone Number (10 digits): ");
                            phone = sc.nextLine();

                            if (phone.matches("\\d{10}"))
                                break;
                            else
                                System.out.println("Invalid Phone Number!");
                        }

                        String insert = "INSERT INTO users VALUES(?,?,?,?,?)";

                        PreparedStatement ps = con.prepareStatement(insert);

                        ps.setString(1, username);
                        ps.setString(2, password);
                        ps.setString(3, hospitalName);
                        ps.setString(4, address);
                        ps.setString(5, phone);

                        ps.executeUpdate();

                        System.out.println("Signup Successful!");
                        loggedIn = true;
                    }

                    if (loggedIn) {

                        int bloodType;

                        while (true) {

                            System.out.println("\nSelect Blood Type:");
                            System.out.println("1. O+");
                            System.out.println("2. O-");
                            System.out.println("3. A+");
                            System.out.println("4. A-");
                            System.out.println("5. B+");
                            System.out.println("6. B-");
                            System.out.println("7. AB+");
                            System.out.println("8. AB-");

                            System.out.print("Enter choice: ");

                            bloodType = sc.nextInt();

                            if (bloodType >= 1 && bloodType <= 8)
                                break;
                            else
                                System.out.println("Invalid blood type!");
                        }

                        int units;

                        while (true) {

                            System.out.print("\nEnter units required (1-10): ");
                            units = sc.nextInt();

                            if (units >= 1 && units <= 10)
                                break;
                            else
                                System.out.println("Only 1-10 units allowed!");
                        }

                        sc.nextLine();

                        String bloodTypes[] = {"O+","O-","A+","A-","B+","B-","AB+","AB-"};
                        String selectedBlood = bloodTypes[bloodType-1];

                        LocalDate requiredDate;
                        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

                        while (true) {

                            System.out.print("\nEnter required date (DD/MM/YYYY): ");
                            String dateInput = sc.nextLine();

                            try {

                                requiredDate = LocalDate.parse(dateInput, dateFormatter);

                                if (requiredDate.isAfter(LocalDate.now()))
                                    break;
                                else
                                    System.out.println("Date must be future date!");

                            } catch (Exception e) {
                                System.out.println("Invalid date format!");
                            }
                        }

                        LocalTime requiredTime;
                        DateTimeFormatter timeFormatter =
                                DateTimeFormatter.ofPattern("h:mm a", Locale.ENGLISH);

                        while (true) {

                            System.out.print("\nEnter required time (hh:mm AM/PM): ");
                            String timeInput = sc.nextLine().toUpperCase();

                            try {

                                requiredTime = LocalTime.parse(timeInput, timeFormatter);

                                LocalTime start = LocalTime.of(9,0);
                                LocalTime end = LocalTime.of(17,0);

                                if(requiredTime.isBefore(start) || requiredTime.isAfter(end))
                                    System.out.println("Time must be between 9 AM - 5 PM");
                                else
                                    break;

                            } catch(DateTimeParseException e){
                                System.out.println("Invalid time format!");
                            }
                        }

                        String checkQuery="SELECT units FROM blood_stock WHERE blood_type=?";
                        PreparedStatement check=con.prepareStatement(checkQuery);

                        check.setString(1,selectedBlood);

                        ResultSet rs=check.executeQuery();

                        if(rs.next()){

                            int availableUnits=rs.getInt("units");

                            if(availableUnits>=units){

                                int remaining=availableUnits-units;

                                String updateQuery="UPDATE blood_stock SET units=? WHERE blood_type=?";
                                PreparedStatement update=con.prepareStatement(updateQuery);

                                update.setInt(1,remaining);
                                update.setString(2,selectedBlood);

                                update.executeUpdate();

                                System.out.println("\n===== THANK YOU =====");
                                System.out.println("Blood Type Available: "+selectedBlood);
                                System.out.println("Hospital: "+hospitalName);
                                System.out.println("You can collect blood on "
                                        +requiredDate.format(dateFormatter)
                                        +" at "
                                        +requiredTime.format(timeFormatter));
                            }
                            else{
                                System.out.println("\n===== THANK YOU =====");
                                System.out.println("Requested Units Not Available");
                                System.out.println("Available Units: "+availableUnits);
                            }

                        }
                        else{
                            System.out.println("\n===== THANK YOU =====");
                            System.out.println("Blood Type Not Available");
                        }
                    }

                // } else if (choice == 4) {

                //     System.out.println("Exiting...");
                //     break;

                // } else {

                //     System.out.println("Module not available.");
}
            //  con.close();

}
catch (Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}


    
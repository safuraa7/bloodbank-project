import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.sql.*;

class Donor {
String name, gender, dob, bloodGroup, mobile, email, city, state, pin, password;
int age, weight, lastDonationMonths;
String appointmentDate, appointmentTime;

Donor(String name, int age, String gender, String dob, int weight, String bloodGroup,  
      String mobile, String email, String city, String state, String pin, int lastDonationMonths, String password) {  
    this.name = name;  
    this.age = age;  
    this.gender = gender;  
    this.dob = dob;  
    this.weight = weight;  
    this.bloodGroup = bloodGroup;  
    this.mobile = mobile;  
    this.email = email;  
    this.city = city;  
    this.state = state;  
    this.pin = pin;  
    this.lastDonationMonths = lastDonationMonths;  
    this.password = password;  
    this.appointmentDate = "";  
    this.appointmentTime = "";  
}

}

public class Main {
static Scanner sc = new Scanner(System.in);
    static Connection conn;

    static void connectDB() {
        try {
            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/bloodbank",
                "root",
                "BloodBproject"
            );
            System.out.println("Database Connected Successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

public static void main(String[] args) { 
    connectDB(); 
    while (true) {  
        System.out.println("\n===== LOGIN AS =====");  
        System.out.println("1. Donor");  
        System.out.println("2. Admin");  
        System.out.println("3. Recipient");  
        System.out.println("4. Exit");  
        System.out.print("Choose option: ");  

        int choice = readNumber();  
        switch (choice) {  
            case 1: donorModule(); break;  
            case 2: System.out.println("Admin module not implemented yet."); break;  
            case 3: System.out.println("Recipient module not implemented yet."); break;  
            case 4: System.out.println("Exiting system..."); return;  
            default: System.out.println("Invalid option.");  
        }  
    }  
}  

// ================== DONOR MODULE ==================  
static void donorModule() {  
    System.out.println("\n--- ELIGIBILITY CHECK ---");  
    String[] questions = {  
        "Do you have active infection (fever/cold/flu)?",  
        "Do you have anemia or low hemoglobin?",  
        "Do you have HIV/AIDS?",  
        "Do you have Hepatitis B or C?",  
        "Do you have Tuberculosis?",  
        "Do you have Cancer?",  
        "Do you have Heart or Lung Disease?",  
        "Do you have uncontrolled Diabetes/BP?",  
        "Had major surgery in last 6 months?",  
        "Had blood transfusion recently?",  
        "Had organ transplant?",  
        "Took antibiotics recently?",  
        "Are you below 18 or above 65 years?",  
        "Is your weight below 45kg?",  
        "Are you pregnant or delivered in last 6 months?",  
        "Recent tattoo or piercing?",  
        "Recent vaccination?",  
        "Consumed alcohol in last 24 hours?"  
    };  
    for (String q : questions) {  
        if (!askYN(q)) return;  
    }  

    System.out.println("\nYou are eligible to proceed.");  
    while (true) {  
        System.out.println("\n1. Login");  
        System.out.println("2. Don't have an account?");  
        System.out.println("0. Back");  
        System.out.print("Choose option: ");  
        int option = readNumber();  
        if (option == 1) login();  
        else if (option == 2) register();  
        else if (option == 0) return;  
        else System.out.println("Invalid option.");  
    }  
}  

// ================== LOGIN ==================   
    static void login() {

    System.out.print("Enter Phone Number : ");
    String phone = readDigits(10);

    System.out.print("Enter Password: ");
    String password = sc.next();

    try {
        String sql = "SELECT * FROM donors WHERE mobile=? AND password=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, phone);
        ps.setString(2, password);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

    System.out.println("\nWelcome " + rs.getString("name") + "! Thank you for being a lifesaver.");

    Donor donor = new Donor(
        rs.getString("name"),
        rs.getInt("age"),
        rs.getString("gender"),
        rs.getString("dob"),
        rs.getInt("weight"),
        rs.getString("bloodGroup"),
        rs.getString("mobile"),
        rs.getString("email"),
        rs.getString("city"),
        rs.getString("state"),
        rs.getString("pin"),
        rs.getInt("lastDonationMonths"),
        rs.getString("password")
    );

    donorDashboard(donor);

} else {
    System.out.println("Invalid account. Please check phone number and password.");
}

    } catch (Exception e) {
      e.printStackTrace();
 }
} 

static void donorDashboard(Donor donor) {  
    while (true) {  
        System.out.println("\n--- DONOR DASHBOARD ---");  
        System.out.println("1. View Profile");  
        System.out.println("2. View Appointment");  
        System.out.println("3. Schedule New Donation");  
        System.out.println("4. Logout");  
        System.out.print("Choose option: ");  
        int choice = readNumber();  
        switch (choice) {  
            case 1: viewProfile(donor); break;  
            case 2: viewAppointment(donor); break;  
            case 3: scheduleDonation(donor); break;  
            case 4: return;  
            default: System.out.println("Invalid option.");  
        }  
    }  
}  

static void viewProfile(Donor donor) {  
    System.out.println("\n--- PROFILE ---");  
    System.out.println("Name: " + donor.name);  
    System.out.println("Age: " + donor.age);  
    System.out.println("Gender: " + donor.gender);  
    System.out.println("DOB: " + donor.dob);  
    System.out.println("Weight: " + donor.weight + " kg");  
    System.out.println("Blood Group: " + donor.bloodGroup);  
    System.out.println("Mobile: " + donor.mobile);  
    System.out.println("Email: " + donor.email);  
    System.out.println("City: " + donor.city);  
    System.out.println("State: " + donor.state);  
    System.out.println("Pin: " + donor.pin);  
    System.out.println("Last Donation: " + donor.lastDonationMonths + " months ago");  
}  

static void viewAppointment(Donor donor) {  
    System.out.println("\n--- APPOINTMENT DETAILS ---");  
    if (donor.appointmentDate.isEmpty()) System.out.println("No appointment scheduled.");  
    else System.out.println("Your appointment is on " + donor.appointmentDate + " at " + donor.appointmentTime);  
}  

static void scheduleDonation(Donor donor) {  
    if (donor.lastDonationMonths < 3) {  
        System.out.println("\nYou cannot schedule a new donation now. Please wait until 3 months have passed since your last donation.");  
        return;  
    }  

    System.out.println("\n--- SCHEDULE NEW DONATION ---");  
    LocalDate date = null;  
    while (true) {  
        System.out.print("Enter preferred date (dd/MM/yyyy): ");  
        String s = sc.next();  
        try {  
            date = LocalDate.parse(s, DateTimeFormatter.ofPattern("dd/MM/yyyy"));  
            if (!date.isAfter(LocalDate.now())) {  
                System.out.println("Date must be in the future.");  
            } else break;  
        } catch (DateTimeParseException e) {  
            System.out.println("Invalid date format.");  
        }  
    }  

  String time;

while (true) {

    System.out.print("Enter preferred time (hh:mm AM/PM): ");
    sc.nextLine();
    time = sc.nextLine().trim().toUpperCase();

    try {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("h:mm a", Locale.ENGLISH);

        LocalTime enteredTime = LocalTime.parse(time, formatter);

        LocalTime start = LocalTime.of(9, 0);
        LocalTime end   = LocalTime.of(17, 0);

        if (enteredTime.isBefore(start) || enteredTime.isAfter(end)) {
            System.out.println("Sorry, donations allowed only between 9:00 AM and 5:00 PM.");
        } else {
            break;
        }

    } catch (DateTimeParseException e) {
        System.out.println("Invalid time format! Please use hh:mm AM/PM (Example: 9:30 AM)");
    }
}
donor.appointmentDate = date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
donor.appointmentTime = time;
System.out.println("\nThank you! Your slot is confirmed on " + donor.appointmentDate + " at " + donor.appointmentTime);
try {
    String updateSql = "UPDATE donors SET appointmentDate=?, appointmentTime=? WHERE mobile=?";

    PreparedStatement ps = conn.prepareStatement(updateSql);

    ps.setString(1, donor.appointmentDate);
    ps.setString(2, donor.appointmentTime);
    ps.setString(3, donor.mobile);

    int rows = ps.executeUpdate();   // ⭐ VERY IMPORTANT

    if (rows > 0) {
        System.out.println("Appointment saved successfully!");
    } else {
        System.out.println("No record updated.");
    }

} catch (Exception e) {
    e.printStackTrace();
}
}

// ================== REGISTRATION ==================  
static void register() {  
  
      System.out.println("\n--- DONOR REGISTRATION FORM ---");  
    System.out.print("Name: "); String name = readLetters();  
    System.out.print("Age: "); int age = readNumber();  
    System.out.print("Gender (M/F): "); char g = readGender(); String gender = String.valueOf(g);  
    System.out.print("Date of Birth (dd/MM/yyyy): "); String dob = readDOB();  
    System.out.print("Weight (kg): "); int weight = readNumber();  

    System.out.println("Blood Group Options:");  
    System.out.println("1. O+ 2. A+ 3. B+ 4. AB+ 5. O- 6. A- 7. B- 8. AB-");  
    int bgOpt = readRange(1,8);  
    String[] bgMap = {"O+", "A+", "B+", "AB+", "O-", "A-", "B-", "AB-"};  
    String bloodGroup = bgMap[bgOpt-1];  

    System.out.print("Mobile Number (10 digits): "); String mobile = readDigits(10);  
    System.out.print("Password: "); String password = sc.next();  

    System.out.print("Email : "); String email = readGmail();  
    System.out.print("City: "); String city = readCity();  
    System.out.print("State: "); String state = readState();  
    System.out.print("Pin Code (6 digits): "); String pin = readDigits(6);  
    System.out.print("How many months since last donation? "); int months = readNumber();  

    if (months < 3) {  
        System.out.println("\n Thank you for your willingness. You can donate blood only after 3 months since last donation.");  
        return;  
    }      
    try {
    String sql = "INSERT INTO donors(name, age, gender, dob, weight, bloodGroup, mobile, email, city, state, pin, lastDonationMonths, password, appointmentDate, appointmentTime) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    PreparedStatement ps = conn.prepareStatement(sql);

    ps.setString(1, name);
    ps.setInt(2, age);
    ps.setString(3, gender);
    ps.setString(4, dob);
    ps.setInt(5, weight);
    ps.setString(6, bloodGroup);
    ps.setString(7, mobile);
    ps.setString(8, email);
    ps.setString(9, city);
    ps.setString(10, state);
    ps.setString(11, pin);
    ps.setInt(12, months);
    ps.setString(13, password);
    ps.setString(14, "");
    ps.setString(15, "");

    ps.executeUpdate();

    System.out.println("\nRegistration successful!");
} catch (Exception e) {
    e.printStackTrace();
}  System.out.println("\nRegistration successful. Redirecting to Appointment section...");  
}  

// ================== VALIDATION METHODS ==================  
static boolean askYN(String question) {  
    while (true) {  
        System.out.print(question + " (Y/N): ");  
        String input = sc.next();  
        if (input.equalsIgnoreCase("Y") || input.equalsIgnoreCase("YES")) {  
            System.out.println("\n Thank you for your willingness.");  
            System.out.println("Based on your response, you are not eligible to donate blood.");  
            return false;  
        } else if (input.equalsIgnoreCase("N") || input.equalsIgnoreCase("NO")) return true;  
        else System.out.println("Invalid input. Enter yes or no only.");  
    }  
}  

static int readNumber() {  
    while (true) {  
        String s = sc.next();  
        if (s.matches("\\d+")) return Integer.parseInt(s);  
        System.out.print("Enter numbers only: ");  
    }  
}  

static String readDigits(int length) {  
    while (true) {  
        String s = sc.next();  
        if (s.matches("\\d{" + length + "}")) return s;  
        System.out.print("Enter exactly " + length + " digits: ");  
    }  
}  

static String readLetters() {  
    while (true) {  
        String s = sc.next();  
        if (s.matches("[A-Za-z]+")) return s;  
        System.out.print("enter Letters only: ");  
    }  
}  

static char readGender() {  
    while (true) {  
        char c = sc.next().charAt(0);  
        if (c=='M'||c=='m'||c=='F'||c=='f') return c;  
        System.out.print("Enter M or F only: ");  
    }  
}  

static int readRange(int min, int max) {  
    while (true) {  
        int n = readNumber();  
        if (n >= min && n <= max) return n;  
        System.out.print("Choose between " + min + " and " + max + ": ");  
    }  
}  

static String readDOB() {  
    while (true) {  
        String s = sc.next();  
        if (s.matches("\\d{2}/\\d{2}/\\d{4}")) return s;  
        System.out.print("Format must be dd/MM/yyyy: ");  
    }  
}  

static String readGmail() {  
    while (true) {  
        String s = sc.next();  
        if (s.endsWith("@gmail.com")) return s;  
        System.out.print("Email must end with @gmail.com: ");  
    }  
}  

static String readCity() {  
    String[] cities = {"Delhi","Mumbai","Chennai","Kolkata","Bangalore","Hyderabad","Ahmedabad","Pune"};  
    while (true) {  
        String input = sc.next();  
        for (String c : cities)  
            if (c.equalsIgnoreCase(input)) return input;  
        System.out.print("Enter valid Indian metro city: ");  
    }  
}  

static String readState() {  
    String[] states = {"TamilNadu","Karnataka","Maharashtra","Delhi","Telangana",  
                       "Gujarat","Kerala","Rajasthan","Punjab","WestBengal"};  
    while (true) {  
        String input = sc.next();  
        for (String s : states)  
            if (s.equalsIgnoreCase(input)) return input;  
        System.out.print("Enter valid Indian state: ");  
    }  
}

}
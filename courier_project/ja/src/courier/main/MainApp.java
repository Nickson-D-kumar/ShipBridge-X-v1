package courier.main;

import courier.model.*;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;

public class MainApp {

    static ArrayList<Customer> customers = new ArrayList<>();
    static ArrayList<Employee> employees = new ArrayList<>();
    static ArrayList<Courier>  couriers  = new ArrayList<>();
    static ArrayList<Payment>  payments  = new ArrayList<>();

    // Separate file for each entity
    static final String EMPLOYEES_FILE = "employees.txt";
    static final String CUSTOMERS_FILE = "customers.txt";
    static final String COURIERS_FILE  = "couriers.txt";
    static final String PAYMENTS_FILE  = "payments.txt";

    // ========================= MAIN =========================

    public static void main(String[] args) {

        loadEmployeesFromFile();
        if (employees.isEmpty()) loadDefaultEmployees();

        loadCustomersFromFile();
        loadCouriersFromFile();
        loadPaymentsFromFile();

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== COURIER SYSTEM =====");
            System.out.println("1. Admin");
            System.out.println("2. Employee");
            System.out.println("3. Customer");
            System.out.println("0. Exit");
            System.out.print("Select user: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: adminLogin(sc);    break;
                case 2: employeeLogin(sc); break;
                case 3: customerMenu(sc);  break;
            }

        } while (choice != 0);

        // Save everything on exit
        saveEmployeesToFile();
        saveCustomersToFile();
        saveCouriersToFile();
        savePaymentsToFile();

        System.out.println("All data saved. Goodbye!");
        sc.close();
    }

    // ==================== FILE I/O: EMPLOYEES ====================

    static void saveEmployeesToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(EMPLOYEES_FILE))) {
            for (Employee e : employees) {
                // Format: empId|name|address|phone|username|password|pincode|availability
                String password = AuthSystem.getPasswordFor(e.getUsername());
                pw.println(e.getEmpId()       + "|" + e.getName()         + "|" +
                           e.getAddress()     + "|" + e.getPhone()        + "|" +
                           e.getUsername()    + "|" + password            + "|" +
                           e.getPincode()     + "|" + e.getAvailability());
            }
            System.out.println("Employees saved -> " + EMPLOYEES_FILE);
        } catch (IOException ex) {
            System.out.println("Error saving employees: " + ex.getMessage());
        }
    }

    static void loadEmployeesFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(EMPLOYEES_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p.length == 8) {
                    Employee emp = new Employee(
                        Integer.parseInt(p[0]), p[1], p[2],
                        Long.parseLong(p[3]), p[4], Integer.parseInt(p[6])
                    );
                    emp.setAvailability(p[7]);
                    employees.add(emp);
                    AuthSystem.addEmployeeLogin(p[4], p[5]);
                }
            }
            if (!employees.isEmpty())
                System.out.println("Loaded " + employees.size() + " employee(s).");
        } catch (IOException ex) { /* first run */ }
    }

    // ==================== FILE I/O: CUSTOMERS ====================

    static void saveCustomersToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(CUSTOMERS_FILE))) {
            for (Customer c : customers) {
                // Format: customerID|name|address|phone|username|password
                String password = AuthSystem.getPasswordFor(c.getUsername());
                pw.println(c.getCustomerID() + "|" + c.getName()    + "|" +
                           c.getAddress()    + "|" + c.getPhone()   + "|" +
                           c.getUsername()   + "|" + password);
            }
            System.out.println("Customers saved -> " + CUSTOMERS_FILE);
        } catch (IOException ex) {
            System.out.println("Error saving customers: " + ex.getMessage());
        }
    }

    static void loadCustomersFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(CUSTOMERS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p.length == 6) {
                    Customer c = new Customer(
                        Integer.parseInt(p[0]), p[1], p[2],
                        Long.parseLong(p[3]), p[4]
                    );
                    customers.add(c);
                    AuthSystem.signUpCustomerWithPassword(p[4], p[5]);
                }
            }
            if (!customers.isEmpty())
                System.out.println("Loaded " + customers.size() + " customer(s).");
        } catch (IOException ex) { /* first run */ }
    }

    // ==================== FILE I/O: COURIERS ====================

    static void saveCouriersToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(COURIERS_FILE))) {
            for (Courier c : couriers) {
                // Format: trackingID|receiverName|destination|weight|status|cost|paymentStatus|senderUsername|empUsername
                pw.println(c.toFileString());
            }
            System.out.println("Couriers saved -> " + COURIERS_FILE);
        } catch (IOException ex) {
            System.out.println("Error saving couriers: " + ex.getMessage());
        }
    }

    static void loadCouriersFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(COURIERS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p.length == 9) {
                    int    trackingID    = Integer.parseInt(p[0]);
                    String receiverName  = p[1];
                    String destination   = p[2];
                    double weight        = Double.parseDouble(p[3]);
                    String status        = p[4];
                    double cost          = Double.parseDouble(p[5]);
                    String paymentStatus = p[6];
                    String senderUser    = p[7];
                    String empUser       = p[8];

                    Customer sender = findCustomerByUsername(senderUser);
                    Employee emp    = findEmployeeByUsername(empUser);

                    if (sender != null && emp != null) {
                        Courier c = new Courier(trackingID, receiverName, destination,
                                                weight, status, cost, paymentStatus,
                                                sender, emp);
                        couriers.add(c);
                    }
                }
            }
            if (!couriers.isEmpty())
                System.out.println("Loaded " + couriers.size() + " courier(s).");
        } catch (IOException ex) { /* first run */ }
    }

    // ==================== FILE I/O: PAYMENTS ====================

    static void savePaymentsToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(PAYMENTS_FILE))) {
            for (Payment p : payments) {
                pw.println(p.toFileString());
            }
            System.out.println("Payments saved -> " + PAYMENTS_FILE);
        } catch (IOException ex) {
            System.out.println("Error saving payments: " + ex.getMessage());
        }
    }

    static void loadPaymentsFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(PAYMENTS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p.length == 7) {
                    Payment pay = new Payment(
                        Integer.parseInt(p[0]),
                        Integer.parseInt(p[1]),
                        p[2],
                        Double.parseDouble(p[3]),
                        p[4], p[5], p[6]
                    );
                    payments.add(pay);
                }
            }
            if (!payments.isEmpty())
                System.out.println("Loaded " + payments.size() + " payment(s).");
        } catch (IOException ex) { /* first run */ }
    }

    // ==================== DEFAULT EMPLOYEES ====================

    static void loadDefaultEmployees() {
        ArrayList<Employee> defaults  = DefaultEmployees.getDefaultEmployees();
        String[]            passwords = DefaultEmployees.getDefaultPasswords();
        for (int i = 0; i < defaults.size(); i++) {
            Employee e = defaults.get(i);
            employees.add(e);
            AuthSystem.addEmployeeLogin(e.getUsername(), passwords[i]);
        }
        System.out.println("Loaded " + defaults.size() + " default employees.");
    }

    // ==================== HELPERS ====================

    static Customer findCustomerByUsername(String username) {
        for (Customer c : customers)
            if (c.getUsername().equals(username)) return c;
        return null;
    }

    static Employee findEmployeeByUsername(String username) {
        for (Employee e : employees)
            if (e.getUsername().equals(username)) return e;
        return null;
    }

    static Payment findPaymentByTrackingID(int trackingID) {
        for (Payment p : payments)
            if (p.getTrackingID() == trackingID) return p;
        return null;
    }

    // ==================== ADMIN ====================

    static void adminLogin(Scanner sc) {
        System.out.print("Admin username: ");
        String user = sc.nextLine();
        System.out.print("Password: ");
        String pass = sc.nextLine();

        UserAccount acc = AuthSystem.login(user, pass);
        if (acc == null || !acc.getRole().equals("ADMIN")) {
            System.out.println("Invalid admin login!");
            return;
        }

        int ch;
        do {
            System.out.println("\n--- ADMIN PANEL ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. View All Couriers");
            System.out.println("4. View All Payments");
            System.out.println("5. View All Customers");
            System.out.println("0. Logout");

            ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:
                    System.out.print("Employee Name: ");     String name = sc.nextLine();
                    System.out.print("Address: ");           String addr = sc.nextLine();
                    System.out.print("Phone: ");             long   phone = sc.nextLong(); sc.nextLine();
                    System.out.print("Pincode: ");           int    pin  = sc.nextInt();  sc.nextLine();
                    System.out.print("Create Username: ");   String uname = sc.nextLine();
                    System.out.print("Create Password: ");   String pwd   = sc.nextLine();

                    Employee newEmp = new Employee(employees.size() + 1, name, addr, phone, uname, pin);
                    employees.add(newEmp);
                    AuthSystem.addEmployeeLogin(uname, pwd);
                    System.out.println("Employee Added!");
                    break;

                case 2:
                    if (employees.isEmpty()) {
                        System.out.println("No employees.");
                    } else {
                        System.out.println("\n--- EMPLOYEE LIST ---");
                        for (Employee e : employees)
                            System.out.println("ID: " + e.getEmpId() +
                                " | " + e.getName() +
                                " | Phone: " + e.getPhone() +
                                " | Pincode: " + e.getPincode() +
                                " | Status: " + e.getAvailability());
                    }
                    break;

                case 3:
                    if (couriers.isEmpty()) {
                        System.out.println("No couriers.");
                    } else {
                        System.out.println("\n--- ALL COURIERS ---");
                        for (Courier c : couriers) System.out.println(c.getDetails());
                    }
                    break;

                case 4:
                    if (payments.isEmpty()) {
                        System.out.println("No payments.");
                    } else {
                        System.out.println("\n--- ALL PAYMENTS ---");
                        for (Payment p : payments) System.out.println(p.getDetails());
                    }
                    break;

                case 5:
                    if (customers.isEmpty()) {
                        System.out.println("No customers.");
                    } else {
                        System.out.println("\n--- ALL CUSTOMERS ---");
                        for (Customer c : customers)
                            System.out.println("ID: " + c.getCustomerID() +
                                " | " + c.getName() +
                                " | Phone: " + c.getPhone() +
                                " | Username: " + c.getUsername());
                    }
                    break;
            }
        } while (ch != 0);
    }

    // ==================== EMPLOYEE ====================

    static void employeeLogin(Scanner sc) {
        System.out.print("Username: "); String user = sc.nextLine();
        System.out.print("Password: "); String pass = sc.nextLine();

        UserAccount acc = AuthSystem.login(user, pass);
        if (acc == null || !acc.getRole().equals("EMPLOYEE")) {
            System.out.println("Invalid employee login!");
            return;
        }

        Employee currentEmp = findEmployeeByUsername(user);
        if (currentEmp == null) return;

        int ch;
        do {
            System.out.println("\n--- EMPLOYEE PANEL [" + currentEmp.getName() + "] ---");
            System.out.println("1. View Assigned Deliveries");
            System.out.println("2. Update Courier Status");
            System.out.println("3. Change Availability");
            System.out.println("0. Logout");

            ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:
                    boolean found = false;
                    System.out.println("\nAssigned Deliveries:");
                    for (Courier c : couriers) {
                        if (c.getEmployee() == currentEmp) {
                            System.out.println(c.getDetails());
                            found = true;
                        }
                    }
                    if (!found) System.out.println("No deliveries assigned.");
                    break;

                case 2:
                    System.out.print("Enter Tracking ID: ");
                    int id = sc.nextInt(); sc.nextLine();
                    boolean updated = false;
                    for (Courier c : couriers) {
                        if (c.getTrackingID() == id && c.getEmployee() == currentEmp) {
                            System.out.println("Status options: Booked | In Transit | Out for Delivery | Delivered");
                            System.out.print("Enter New Status: ");
                            String newStatus = sc.nextLine();
                            c.updateStatus(newStatus);
                            System.out.println("Status updated to: " + newStatus);
                            if (newStatus.trim().equalsIgnoreCase("Delivered")) {
                                currentEmp.markFree();
                                System.out.println("You are now FREE for new deliveries.");
                            }
                            updated = true;
                            break;
                        }
                    }
                    if (!updated) System.out.println("Tracking ID not found or not assigned to you.");
                    break;

                case 3:
                    System.out.println("1. FREE\n2. ON_LEAVE");
                    int opt = sc.nextInt(); sc.nextLine();
                    currentEmp.setAvailability(opt == 1 ? "FREE" : "ON_LEAVE");
                    System.out.println("Availability set to: " + currentEmp.getAvailability());
                    break;
            }
        } while (ch != 0);
    }

    // ==================== CUSTOMER ====================

    static void customerMenu(Scanner sc) {
        System.out.println("1. New Customer\n2. Existing Customer");
        int opt = sc.nextInt(); sc.nextLine();
        if (opt == 1) registerCustomer(sc);
        else          loginCustomer(sc);
    }

    static void registerCustomer(Scanner sc) {
        System.out.print("Create Username: "); String username = sc.nextLine();
        System.out.print("Create Password: "); String password = sc.nextLine();

        if (!AuthSystem.signUpCustomer(username, password)) {
            System.out.println("Username already exists!");
            return;
        }

        System.out.print("Name: ");    String name = sc.nextLine();
        System.out.print("Address: "); String addr = sc.nextLine();
        System.out.print("Phone: ");   long phone  = sc.nextLong(); sc.nextLine();

        customers.add(new Customer(name, addr, phone, username));
        System.out.println("Registration Successful! Please login.");
    }

    static void loginCustomer(Scanner sc) {
        System.out.print("Username: "); String user = sc.nextLine();
        System.out.print("Password: "); String pass = sc.nextLine();

        UserAccount acc = AuthSystem.login(user, pass);
        if (acc == null || !acc.getRole().equals("CUSTOMER")) {
            System.out.println("Invalid login!");
            return;
        }

        Customer current = findCustomerByUsername(user);
        if (current == null) return;

        int ch;
        do {
            System.out.println("\n--- CUSTOMER MENU [" + current.getName() + "] ---");
            System.out.println("1. Book Courier");
            System.out.println("2. Track Courier");
            System.out.println("3. View My Couriers");
            System.out.println("4. View My Payments");
            System.out.println("0. Logout");

            ch = sc.nextInt(); sc.nextLine();

            switch (ch) {

                // ── BOOK COURIER ──
                case 1:
                    System.out.print("Receiver Name: ");       String rec     = sc.nextLine();
                    System.out.print("Destination: ");         String dest    = sc.nextLine();
                    System.out.print("Destination Pincode: "); int    destPin = sc.nextInt();
                    System.out.print("Weight (kg): ");         double w       = sc.nextDouble(); sc.nextLine();

                    Employee emp = findNearestEmployee(destPin);
                    if (emp == null) break;

                    Courier newCourier = new Courier(current, rec, dest, w, emp);
                    emp.markBusy();

                    System.out.println("\nCourier Details:");
                    System.out.println("  Tracking ID : " + newCourier.getTrackingID());
                    System.out.println("  Destination : " + dest);
                    System.out.println("  Weight      : " + w + " kg");
                    System.out.println("  Cost        : Rs." + newCourier.getCost());
                    System.out.println("  Employee    : " + emp.getName() +
                                       " (" + emp.getPhone() + ")");

                    // Mandatory payment immediately
                    Payment payment = Payment.processPayment(
                            sc, newCourier.getTrackingID(),
                            current.getUsername(), newCourier.getCost());

                    if (payment == null) {
                        // Payment failed — cancel the booking
                        emp.markFree();
                        System.out.println("Booking cancelled due to payment failure.");
                        break;
                    }

                    newCourier.markPaymentPaid();
                    couriers.add(newCourier);
                    payments.add(payment);

                    System.out.println("Courier Booked Successfully!");
                    System.out.println("Tracking ID : " + newCourier.getTrackingID());
                    System.out.println("Payment ID  : " + payment.getPaymentID());
                    break;

                // ── TRACK COURIER ──
                case 2:
                    System.out.print("Enter Tracking ID: ");
                    int trackID = sc.nextInt(); sc.nextLine();
                    boolean trackFound = false;
                    for (Courier c : couriers) {
                        if (c.getTrackingID() == trackID && c.getSender() == current) {
                            System.out.println(c.getTrackingReport());
                            trackFound = true;
                            break;
                        }
                    }
                    if (!trackFound)
                        System.out.println("Tracking ID not found or does not belong to you.");
                    break;

                // ── VIEW MY COURIERS ──
                case 3:
                    boolean anyFound = false;
                    System.out.println("\nYour Couriers:");
                    for (Courier c : couriers) {
                        if (c.getSender() == current) {
                            System.out.println(c.getDetails());
                            anyFound = true;
                        }
                    }
                    if (!anyFound) System.out.println("No couriers found.");
                    break;

                // ── VIEW MY PAYMENTS ──
                case 4:
                    boolean anyPay = false;
                    System.out.println("\nYour Payments:");
                    for (Payment p : payments) {
                        if (p.getCustomerUsername().equals(current.getUsername())) {
                            System.out.println(p.getDetails());
                            anyPay = true;
                        }
                    }
                    if (!anyPay) System.out.println("No payment records found.");
                    break;
            }
        } while (ch != 0);
    }

    // ==================== EMPLOYEE FINDER ====================

    static Employee findNearestEmployee(int destPin) {
        if (employees.isEmpty()) {
            System.out.println("No employees in system!");
            return null;
        }

        Employee nearest = null;
        int minDiff = Integer.MAX_VALUE;

        for (Employee e : employees) {
            if (!e.getAvailability().equals("FREE")) continue;
            int diff = Math.abs(e.getPincode() - destPin);
            if (diff == 0) return e;
            if (diff < minDiff) { minDiff = diff; nearest = e; }
        }

        if (nearest == null)
            System.out.println("No FREE employees available! All are BUSY or ON_LEAVE.");

        return nearest;
    }
}

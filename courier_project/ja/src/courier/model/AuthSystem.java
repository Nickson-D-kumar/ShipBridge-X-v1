package courier.model;

import java.util.ArrayList;

public class AuthSystem {

    public static ArrayList<UserAccount> users = new ArrayList<>();

    // Default admin account
    static {
        users.add(new UserAccount("admin", "admin123", "ADMIN"));
    }

    // Add employee login (by admin or file load)
    public static void addEmployeeLogin(String username, String password) {
        // Avoid duplicates on reload
        for (UserAccount u : users)
            if (u.getUsername().equals(username)) return;
        users.add(new UserAccount(username, password, "EMPLOYEE"));
    }

    // Customer signup (new registration — checks for duplicates)
    public static boolean signUpCustomer(String username, String password) {
        for (UserAccount u : users)
            if (u.getUsername().equals(username)) return false;
        users.add(new UserAccount(username, password, "CUSTOMER"));
        return true;
    }

    // Customer signup from file load (skip duplicate check, password already known)
    public static void signUpCustomerWithPassword(String username, String password) {
        for (UserAccount u : users)
            if (u.getUsername().equals(username)) return;
        users.add(new UserAccount(username, password, "CUSTOMER"));
    }

    // Login
    public static UserAccount login(String username, String password) {
        for (UserAccount u : users)
            if (u.getUsername().equals(username) && u.getPassword().equals(password))
                return u;
        return null;
    }

    // Retrieve stored password for file saving
    public static String getPasswordFor(String username) {
        for (UserAccount u : users)
            if (u.getUsername().equals(username)) return u.getPassword();
        return "unknown";
    }
}

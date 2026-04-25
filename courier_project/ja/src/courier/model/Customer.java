package courier.model;

public class Customer extends Person {

    private static int idCounter = 100;
    private int    customerID;
    private String username;

    public Customer(String name, String address, long phone, String username) {
        super(name, address, phone);
        this.username   = username;
        this.customerID = ++idCounter;
    }

    // Load-from-file constructor (preserves original ID)
    public Customer(int customerID, String name, String address, long phone, String username) {
        super(name, address, phone);
        this.username   = username;
        this.customerID = customerID;
        if (customerID > idCounter) idCounter = customerID;
    }

    public int    getCustomerID() { return customerID; }
    public String getUsername()   { return username; }
}

package courier.model;

public class Employee extends Person {

    private int empId;
    private String username;
    private int pincode;

    // States: FREE (ready for assignment) | BUSY (on active delivery) | ON_LEAVE
    private String availability;

    public Employee(int empId, String name,
                    String address, long phone,
                    String username, int pincode) {
        super(name, address, phone);
        this.empId = empId;
        this.username = username;
        this.pincode = pincode;
        this.availability = "FREE";   // default state
    }

    public int getEmpId() {
        return empId;
    }

    public String getUsername() {
        return username;
    }

    public int getPincode() {
        return pincode;
    }

    public String getAvailability() {
        return availability;
    }

    public void setAvailability(String status) {
        this.availability = status;
    }

    /** Called automatically when a courier is assigned to this employee. */
    public void markBusy() {
        this.availability = "BUSY";
    }

    /** Called automatically when their courier status is set to "Delivered". */
    public void markFree() {
        this.availability = "FREE";
    }
}
package courier.model;

public class Courier {

    private static int trackCounter = 5000;

    private int      trackingID;
    private String   receiverName;
    private String   destination;
    private double   weight;
    private String   status;
    private double   cost;
    private String   paymentStatus;   // PAID | PENDING
    private Customer sender;
    private Employee assignedEmployee;

    // Constructor: new booking
    public Courier(Customer sender, String receiverName,
                   String destination, double weight, Employee emp) {
        this.sender           = sender;
        this.receiverName     = receiverName;
        this.destination      = destination;
        this.weight           = weight;
        this.assignedEmployee = emp;
        this.trackingID       = ++trackCounter;
        this.status           = "Booked";
        this.paymentStatus    = "PENDING";
        calculateCost();
    }

    // Constructor: load from file (no live object refs — used for read-only file records)
    public Courier(int trackingID, String receiverName, String destination,
                   double weight, String status, double cost,
                   String paymentStatus, Customer sender, Employee emp) {
        this.trackingID       = trackingID;
        this.receiverName     = receiverName;
        this.destination      = destination;
        this.weight           = weight;
        this.status           = status;
        this.cost             = cost;
        this.paymentStatus    = paymentStatus;
        this.sender           = sender;
        this.assignedEmployee = emp;
        if (trackingID > trackCounter) trackCounter = trackingID;
    }

    private void calculateCost() {
        cost = weight * 50;   // Rs.50 per kg
    }

    // ── Getters ──
    public int      getTrackingID()   { return trackingID; }
    public String   getReceiverName() { return receiverName; }
    public String   getDestination()  { return destination; }
    public double   getWeight()       { return weight; }
    public String   getStatus()       { return status; }
    public double   getCost()         { return cost; }
    public String   getPaymentStatus(){ return paymentStatus; }
    public Employee getEmployee()     { return assignedEmployee; }
    public Customer getSender()       { return sender; }

    public void updateStatus(String status) {
        this.status = status;
    }

    public void markPaymentPaid() {
        this.paymentStatus = "PAID";
    }

    // Estimated delivery based on current status
    public String getEstimatedDelivery() {
        switch (status.trim().toLowerCase()) {
            case "booked":           return "3-5 business days";
            case "in transit":       return "2-3 business days";
            case "out for delivery": return "Today";
            case "delivered":        return "Delivered";
            default:                 return "To be updated";
        }
    }

    // One-line summary for lists
    public String getDetails() {
        return "TrkID: "       + trackingID   +
               " | To: "      + destination  +
               " | Status: "  + status       +
               " | Cost: Rs." + cost         +
               " | Payment: " + paymentStatus+
               " | Employee: "+ assignedEmployee.getName() +
               " (" + assignedEmployee.getPhone() + ")";
    }

    // Full tracking report shown to customer
    public String getTrackingReport() {
        return "\n====== TRACKING REPORT ======" +
               "\nTracking ID   : " + trackingID +
               "\nReceiver      : " + receiverName +
               "\nDestination   : " + destination +
               "\nWeight        : " + weight + " kg" +
               "\nCost          : Rs." + cost +
               "\nPayment       : " + paymentStatus +
               "\nCurrent Status: " + status +
               "\nEst. Delivery : " + getEstimatedDelivery() +
               "\n--- Assigned Employee ---" +
               "\nName          : " + assignedEmployee.getName() +
               "\nPhone         : " + assignedEmployee.getPhone() +
               "\nPincode Area  : " + assignedEmployee.getPincode() +
               "\n=============================";
    }

    // Pipe-separated line for couriers.txt
    // Format: trackingID|receiverName|destination|weight|status|cost|paymentStatus|senderUsername|empUsername
    public String toFileString() {
        return trackingID    + "|" + receiverName  + "|" + destination + "|" +
               weight        + "|" + status        + "|" + cost        + "|" +
               paymentStatus + "|" + sender.getUsername() + "|" +
               assignedEmployee.getUsername();
    }
}

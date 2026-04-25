package courier.model;

import java.util.Scanner;

public class Payment {

    private static int payCounter = 9000;

    private int    paymentID;
    private int    trackingID;        // linked courier
    private String customerUsername;
    private double amount;
    private String method;            // UPI | CARD | COD
    private String status;            // PAID | PENDING
    private String timestamp;

    // Constructor: new payment
    public Payment(int trackingID, String customerUsername, double amount,
                   String method, String timestamp) {
        this.paymentID        = ++payCounter;
        this.trackingID       = trackingID;
        this.customerUsername = customerUsername;
        this.amount           = amount;
        this.method           = method;
        this.status           = "PAID";
        this.timestamp        = timestamp;
    }

    // Constructor: load from file
    public Payment(int paymentID, int trackingID, String customerUsername,
                   double amount, String method, String status, String timestamp) {
        this.paymentID        = paymentID;
        this.trackingID       = trackingID;
        this.customerUsername = customerUsername;
        this.amount           = amount;
        this.method           = method;
        this.status           = status;
        this.timestamp        = timestamp;
        if (paymentID > payCounter) payCounter = paymentID;
    }

    public int    getPaymentID()        { return paymentID; }
    public int    getTrackingID()       { return trackingID; }
    public String getCustomerUsername() { return customerUsername; }
    public double getAmount()           { return amount; }
    public String getMethod()           { return method; }
    public String getStatus()           { return status; }
    public String getTimestamp()        { return timestamp; }

    public String getDetails() {
        return "PayID: "      + paymentID    +
               " | TrkID: "  + trackingID   +
               " | Customer: "+ customerUsername +
               " | Amount: ₹"+ amount       +
               " | Method: " + method       +
               " | Status: " + status       +
               " | Time: "   + timestamp;
    }

    // Pipe-separated line for payments.txt
    public String toFileString() {
        return paymentID + "|" + trackingID + "|" + customerUsername + "|" +
               amount + "|" + method + "|" + status + "|" + timestamp;
    }

    // Interactive payment flow — returns null if payment fails
    public static Payment processPayment(Scanner sc, int trackingID,
                                         String customerUsername, double amount) {
        System.out.println("\n========== PAYMENT ==========");
        System.out.println("Amount Due  : Rs." + amount);
        System.out.println("Select Payment Method:");
        System.out.println("  1. UPI");
        System.out.println("  2. Card");
        System.out.println("  3. Cash on Delivery (COD)");
        System.out.print("Choice: ");

        int choice = sc.nextInt();
        sc.nextLine();

        String  method  = "COD";
        boolean success = false;

        switch (choice) {
            case 1:
                System.out.print("Enter UPI ID (e.g. name@upi): ");
                String upiId = sc.nextLine().trim();
                if (upiId.contains("@")) {
                    System.out.println("UPI payment of Rs." + amount +
                                       " initiated ... SUCCESS");
                    method  = "UPI";
                    success = true;
                } else {
                    System.out.println("Invalid UPI ID! Payment FAILED.");
                }
                break;

            case 2:
                System.out.print("Enter 16-digit Card Number: ");
                String card = sc.nextLine().replaceAll("\\s+", "");
                if (card.length() == 16 && card.matches("\\d+")) {
                    System.out.print("Enter CVV (3 digits): ");
                    String cvv = sc.nextLine().trim();
                    if (cvv.length() == 3 && cvv.matches("\\d+")) {
                        System.out.println("Card payment of Rs." + amount +
                                           " processed ... SUCCESS");
                        method  = "CARD";
                        success = true;
                    } else {
                        System.out.println("Invalid CVV! Payment FAILED.");
                    }
                } else {
                    System.out.println("Invalid Card Number! Payment FAILED.");
                }
                break;

            case 3:
            default:
                System.out.println("Cash on Delivery selected.");
                System.out.println("Please keep Rs." + amount + " ready at delivery.");
                method  = "COD";
                success = true;
                break;
        }

        if (!success) {
            System.out.println("Payment could not be completed. Booking cancelled.");
            return null;
        }

        // Build simple timestamp
        java.time.LocalDateTime now = java.time.LocalDateTime.now();
        String timestamp = now.getDayOfMonth() + "-" +
                           now.getMonthValue()  + "-" +
                           now.getYear()        + " " +
                           String.format("%02d:%02d", now.getHour(), now.getMinute());

        Payment p = new Payment(trackingID, customerUsername, amount, method, timestamp);
        System.out.println("Payment ID  : " + p.getPaymentID());
        System.out.println("==============================\n");
        return p;
    }
}

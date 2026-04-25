package courier.model;

import java.util.ArrayList;

public class Tracking {

    // Collection: uses ArrayList<Courier> instead of array + count
    public static void trackCourier(ArrayList<Courier> list, int id) {

        for (Courier c : list) {
            if (c.getTrackingID() == id) {
                System.out.println(c.getDetails());
                return;
            }
        }

        System.out.println("Tracking ID not found!");
    }
}

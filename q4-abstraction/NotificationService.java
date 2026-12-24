// Name: Abayateye Reuben Tetteh | Student ID: 22436964 | Question 4

import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    // Field
    private List<Notification> notifications;

    // Constructor
    public NotificationService() {
        notifications = new ArrayList<>();
    }

    // Add notification to queue
    public void enqueue(Notification n) {
        if (n != null) {
            notifications.add(n);
        }
    }

    // Send all notifications
    public void sendAll() {
        for (int i = 0; i < notifications.size(); i++) {
            notifications.get(i).send();
        }
    }

    // Schedule only valid Schedulable notifications
    public void scheduleAll(String dateTime) {
        for (int i = 0; i < notifications.size(); i++) {
            Notification item = notifications.get(i);
            if (item.isValidRecipient() && item instanceof Schedulable s) {
                s.schedule(dateTime);
            }
        }
    }

    // Calculate total cost of valid notifications
    public double totalEstimatedCost() {
        double total = 0.0;
        for (int i = 0; i < notifications.size(); i++) {
            Notification item = notifications.get(i);
            if (item.isValidRecipient()) {
                total = total + item.getCost();
            }
        }
        return Math.round(total * 100.0) / 100.0;
    }
}
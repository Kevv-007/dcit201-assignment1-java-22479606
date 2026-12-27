    //Name: Asare Kevin Sintim
    //Student ID: 22479606
    //Question: 4 - Abstraction

import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private List<Notification> notifications;

    // Constructor
    public NotificationService() {
        notifications = new ArrayList<>();
    }

    // Add a notification
    public void add(Notification notification) {
        notifications.add(notification);
    }

    // Send all notifications and calculate total cost
    public double sendAll() {

        double totalCost = 0;

        System.out.println("===== SENDING NOTIFICATIONS =====");

        for (Notification notification : notifications) {

            System.out.println(notification.send());

            if (notification.isValidRecipient()) {
                totalCost += notification.getCost();
            }
        }

        return totalCost;
    }

    // Schedule valid notifications that support scheduling
    public void scheduleAll(String dateTime) {

        System.out.println("\n===== SCHEDULING NOTIFICATIONS =====");

        for (Notification notification : notifications) {

            if (notification.isValidRecipient()
                    && notification instanceof Schedulable schedulable) {

                schedulable.schedule(dateTime);
            }
        }
    }
}

    //Name: Asare Kevin Sintim
    //Student ID: 22479606
    //Question: 4 - Abstraction

public class NotificationTest {

    public static void main(String[] args) {

        // Create the notification service
        NotificationService service = new NotificationService();

        // Create a long SMS message (170 characters)
        String longSmsMessage = "K".repeat(166);

        // Create different notification objects
        SmsNotification sms = new SmsNotification(
                "0241234567", longSmsMessage
        );

        EmailNotification email = new EmailNotification(
                "student@gmail.com",
                "Welcome to the Student Notification Service."
        );

        PushNotification push = new PushNotification(
                "tok_12345678",
                "You have a new notification."
        );

        // Create an invalid notification
        SmsNotification invalidSms = new SmsNotification(
                "12345",
                "This notification has an invalid phone number."
        );

        // Add notifications to the service
        service.add(sms);
        service.add(email);
        service.add(push);
        service.add(invalidSms);

        // Send all notifications
        double totalCost = service.sendAll();

        // Display total notification cost
        System.out.printf(
                "%nTotal Notification Cost: GHS %.2f%n",
                totalCost
        );

        // Schedule valid schedulable notifications
        service.scheduleAll("28-12-2026 10:00 AM");
    }
}

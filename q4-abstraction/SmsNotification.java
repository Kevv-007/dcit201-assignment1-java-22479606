    //Name: Asare Kevin Sintim
    //Student ID: 22479606
    //Question: 4 - Abstraction

public class SmsNotification extends Notification implements Schedulable {

    // Constructor
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    // Return notification channel
    @Override
    public String getChannel() {
        return "SMS";
    }

    // Validate phone number
    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null
                && getRecipient().matches("0\\d{9}");
    }

    // Calculate SMS cost
    @Override
    public double getCost() {

        int messageLength = getMessage().length();

        int numberOfParts = (int) Math.ceil(messageLength / 160.0);

        return numberOfParts * 0.05;
    }

    // Schedule notification
    @Override
    public void schedule(String dateTime) {
        System.out.println("SMS scheduled for " + dateTime);
    }
}

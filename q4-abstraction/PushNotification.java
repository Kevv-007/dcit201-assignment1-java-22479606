    //Name: Asare Kevin Sintim
    //Student ID: 22479606
    //Question: 4 - Abstraction

public class PushNotification extends Notification {

    // Constructor
    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    // Return notification channel
    @Override
    public String getChannel() {
        return "Push Notification";
    }

    // Validate device token
    @Override
    public boolean isValidRecipient() {

        String token = getRecipient();

        return token != null
                && token.startsWith("tok_")
                && token.length() >= 12;
    }

    // Push notifications are free
    @Override
    public double getCost() {
        return 0.00;
    }
}

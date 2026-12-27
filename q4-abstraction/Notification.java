    //Name: Asare Kevin Sintim
    //Student ID: 22479606
    //Question: 4 - Abstraction


public abstract class Notification {

    private final String recipient;
    private final String message;

    // Constructor
    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    // Getters
    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    // Abstract methods
    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    // Send notification
    public final String send() {

        if (!isValidRecipient()) {
            return "Notification failed: Invalid recipient.";
        }

        String preview = message;

        if (message.length() > 30) {
            preview = message.substring(0, 30) + "...";
        }

        return "Channel: " + getChannel()
                + " | Recipient: " + recipient
                + " | Message: " + preview
                + " | Cost: GHS " + String.format("%.2f", getCost());
    }
}

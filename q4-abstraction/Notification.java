// Name: Abayateye Reuben Tetteh | Student ID: 22436964 | Question 4

public abstract class Notification {
    //Fields
    private String recipient;
    private String message;

    public Notification(String recipient, String message) {
        //Fields are initialized with the provided values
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
    // Abstract methods to be implemented by subclasses.

    public abstract String getChannel();
    public abstract double getCost();
    public abstract boolean isValidRecipient();
// Method to send the notification.
    public final void send() {
        if (!isValidRecipient()) {
            System.out.println("Invalid recipient for " + getChannel() + ": " + recipient);
            return;
        }
        String preview = message;
        if (message.length() > 30) {
            preview = message.substring(0, 30) + "...";
        }
        System.out.println("[" + getChannel() + "] To: " + recipient + " | Message: " + preview + " | Cost: GHS " + getCost());
    }
}

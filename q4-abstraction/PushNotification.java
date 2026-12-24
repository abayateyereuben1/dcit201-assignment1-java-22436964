// Name: Abayateye Reuben Tetteh | Student ID: 22436964 | Question 4

public class PushNotification extends Notification {

    // Constructor
    public PushNotification(String deviceToken, String message) {
        super(deviceToken, message);
    }

    // Overridden abstract methods
    @Override
    public String getChannel() {
        return "PUSH";
    }

    @Override
    public boolean isValidRecipient() {
        String tokenId = getRecipient();
        if (tokenId == null ||tokenId.trim().isEmpty()) {
            return false;
        }
        return true;
    }

    @Override
    public double getCost() {
        return 0.0;
    }
}
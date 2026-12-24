// Name: Abayateye Reuben Tetteh | Student ID: 22436964 | Question 4

public class SmsNotification extends Notification implements Schedulable {

    // Constructor
    public SmsNotification(String phoneNumber, String message) {
        super(phoneNumber, message);
    }

    // Overridden abstract methods
    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        String phoneNumber = getRecipient();
        if (phoneNumber == null || phoneNumber.length() != 10 || !phoneNumber.startsWith("0")) {
            return false;
        }
        for (int i = 0; i < phoneNumber.length(); i++) {
            if (!Character.isDigit(phoneNumber.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public double getCost() {
        int units = (int) Math.ceil(getMessage().length() / 160.0);
        if (units == 0) {
            units = 1;
        }
        return units * 0.05;
    }

    // Interface method
    @Override
    public void schedule(String dateTime) {
        System.out.println("SMS to " + getRecipient() + " scheduled for " + dateTime);
    }
}
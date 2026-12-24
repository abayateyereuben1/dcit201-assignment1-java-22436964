// Name: Abayateye Reuben Tetteh | Student ID: 22436964 | Question 4

public class EmailNotification extends Notification implements Schedulable {

    // Constructor
    public EmailNotification(String emailAddress, String message) {
        super(emailAddress, message);
    }

    // Overridden abstract methods
    @Override
    public String getChannel() {
        return "EMAIL";
    }

    @Override
    public boolean isValidRecipient() {
        String emailAddress = getRecipient();
        if (emailAddress == null) {
            return false;
        }
        int atIndex = emailAddress.indexOf('@');
        if (atIndex <= 0) {
            return false;
        }
        int dotIndex = emailAddress.indexOf('.', atIndex + 2);
        if (dotIndex == -1 || dotIndex >= emailAddress.length() - 1) {
            return false;
        }
        return true;
    }

    @Override
    public double getCost() {
        return 0.02;
    }

    // Interface method
    @Override
    public void schedule(String dateTime) {
        System.out.println("Email to " + getRecipient() + " scheduled for " + dateTime);
    }
}
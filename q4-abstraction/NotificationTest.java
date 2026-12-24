// Name: Abayateye Reuben Tetteh | Student ID: 22436964 | Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        // 1. Valid SMS (short message)
        service.enqueue(new SmsNotification("0591234567", "Your MoMo transfer was successful."));

        // 2. Valid SMS (long message > 160 characters to test 2 SMS units and 30-char preview)
        service.enqueue(new SmsNotification("0247654321", "Dear student, please kindly remember that your DCIT 201 assignment is due in less than 6 days.Do well to submit it on time to avoid penalties on time;Don't forget to make your repository public."));

        // 3. Invalid SMS (incomplete phone number)
        service.enqueue(new SmsNotification("34567", "This SMS has an invalid phone number."));

        // 4. Valid Email (long message > 30 characters)
        service.enqueue(new EmailNotification("rtabayateye@ug.edu.gh", "Welcome to the University of Ghana student notification portal."));

        // 5. Invalid Email (missing @ and dot)
        service.enqueue(new EmailNotification("rtabayateye-ug.edu.gh", "Invalid email address test."));

        // 6. Valid Push Notification (not schedulable)
        service.enqueue(new PushNotification("device_token_abc123", "IA grade posted for DCIT 201!"));

        System.out.println("Scheduling notifications:");
        service.scheduleAll("2026-12-31 09:00");

        System.out.println("\nSending notifications:");
        service.sendAll();
        System.out.println("\nTotal Estimated Cost: GHS " + service.totalEstimatedCost());
    }
}
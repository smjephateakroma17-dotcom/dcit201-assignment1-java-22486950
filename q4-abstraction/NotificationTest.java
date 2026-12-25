// Name: Jephate Akroma Sam
// Student ID: 22486950
// Question 4: Abstraction

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Hello, this is a short SMS message."));
        service.add(new EmailNotification("student@gmail.com", "Your assignment has been received."));
        service.add(new PushNotification("tok_123456789", "You have a new notification."));
        service.add(new SmsNotification("12345", "This SMS has an invalid phone number."));
        service.add(new SmsNotification("0201234567", "This is a long SMS message that we will use to test the SMS charging system. It should be longer than one hundred and sixty characters, so the system will charge for two SMS messages instead of one."));

        double totalCost = service.sendAll();

        System.out.printf("Total Notification Cost: GHS %.2f%n", totalCost);

        service.scheduleAll("2026-12-26 10:00");

    }

}
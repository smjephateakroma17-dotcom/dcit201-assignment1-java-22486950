// Name: Jephate Akroma Sam
// Student ID: 22486950
// Question 4: Abstraction

public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient().matches("0[0-9]{9}");
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public double getCost() {
        return Math.ceil(getMessage().length() / 160.0) * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS scheduled for " + dateTime;
    }

}
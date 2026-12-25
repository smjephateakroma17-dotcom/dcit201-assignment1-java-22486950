// Name: Jephate Akroma Sam
// Student ID: 22486950
// Question 4: Abstraction

public class PushNotification extends Notification {

    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient().startsWith("tok_")
                && getRecipient().length() >= 12;
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    @Override
    public double getCost() {
        return 0.0;
    }

}
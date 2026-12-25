// Name: Jephate Akroma Sam
// Student ID: 22486950
// Question 4: Abstraction

public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public boolean isValidRecipient() {
        String email = getRecipient();
        int atPosition = email.indexOf("@");
        int dotPosition = email.indexOf(".", atPosition);

        return atPosition > 0 && dotPosition > atPosition + 1;
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email scheduled for " + dateTime;
    }

}
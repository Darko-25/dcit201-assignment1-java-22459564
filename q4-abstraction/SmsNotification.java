// Name: Daniel Darko

// ID: 22459564

// Question 4 - Abstraction


public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        if (r == null || r.length() != 10) {
            return false;
        }
        if (!r.startsWith("0")) {
            return false;
        }
        for (int i = 0; i < r.length(); i++) {
            if (!Character.isDigit(r.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public double getCost() {
        int parts = (int) Math.ceil(getMessage().length() / 160.0);
        return parts * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}
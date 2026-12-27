// Name: Daniel Darko

// ID: 22459564

// Question 4 - Abstraction


public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();
    public abstract boolean isValidRecipient();
    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED via " + getChannel() + " to " + recipient + ": Invalid recipient";
        }

        String preview = message;
        if (message.length() > 30) {
            preview = message.substring(0, 30) + "...";
        }

        return getChannel() + " to " + recipient + ": " + preview + " | Cost: GHS " + getCost();
    }
}
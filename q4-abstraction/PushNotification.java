// Name: Wilson Francisca Naa Ayorkor
// Student ID: 22435165
// Question 4: Abstraction

class PushNotification extends Notification {
    public PushNotification(String recipient, String message) { super(recipient, message); }
    @Override public String getChannel() { return "Push"; }
    @Override public boolean isValidRecipient() {
        String r = getRecipient();
        return r != null && r.startsWith("tok_") && r.length() >= 12;
    }
    @Override public double getCost() { return 0; }
}
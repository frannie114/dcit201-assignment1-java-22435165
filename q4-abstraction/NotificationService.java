// Name: Wilson Francisca Naa Ayorkor
// Student ID: 22435165
// Question 4: Abstraction

import java.util.ArrayList;
import java.util.List;

class NotificationService {
    private final List<Notification> items = new ArrayList<>();
    public void add(Notification n) { items.add(n); }
    public double sendAll() {
        double total = 0;
        for (Notification n : items) {
            System.out.println(n.send());
            if (n.isValidRecipient()) total += n.getCost();
        }
        return total;
    }
    public void scheduleAll(String dateTime) {
        for (Notification n : items) {
            if (n.isValidRecipient() && n instanceof Schedulable s)
            System.out.println(s.schedule(dateTime));
        }
    }
}
// Name: Wilson Francisca Naa Ayorkor
// Student ID: 22435165
// Question 4: Abstraction

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241325467", "A".repeat(200)));
        service.add(new EmailNotification("afia@st.ug.edu.gh", "Exams start soon"));
        service.add(new PushNotification("tok_12345678", "Check the portal"));
        service.add(new SmsNotification("234", "Hello"));
        System.out.printf("Total cost: GHS %.2f%n", service.sendAll());
        service.scheduleAll("2027-01-10 09:00");
    }
}
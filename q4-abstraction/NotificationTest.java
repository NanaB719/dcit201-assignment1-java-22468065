// Name: Sackey Nana Banyin Kwamena
// Student ID: 22468065
// Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lectures resume on Monday."));
        // "A".repeat(200) makes a message longer than 160 characters
        service.add(new SmsNotification("0209876543", "A".repeat(200)));
        service.add(new EmailNotification("student@st.ug.edu.gh",
                "Your exam timetable for this semester is now available."));
        service.add(new EmailNotification("wrong-address", "This one should fail."));
        service.add(new PushNotification("tok_abc12345", "New grade posted."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);

        service.scheduleAll("2027-01-15 08:00");
    }
}
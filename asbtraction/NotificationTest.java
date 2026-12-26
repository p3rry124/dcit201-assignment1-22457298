public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lectures start Monday."));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your registration for this semester is now open."));
        service.add(new PushNotification("tok_abc12345", "New grades posted."));
        service.add(new EmailNotification("kofi.ug.edu.gh", "This one should fail."));
        service.add(new SmsNotification("0209876543", "Reminder: pay fees. ".repeat(10)));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-11 08:00");
    }
}

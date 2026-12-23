// Name: Student Name | ID: 12345678 | Question: Q4
import java.util.Locale;

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSms = "A".repeat(200);
        service.add(new SmsNotification("0247591036", "Exam timetable is out."));
        service.add(new SmsNotification("0554150665", "Welcome to the University of Ghana, where excellence meets opportunity! We are delighted to have you join our community of learning, growth, and innovation. Get ready to learn, explore, make memories, and shape your future. Akwaaba! 🇬🇭🎓"));
        service.add(new EmailNotification("makanyele@ug.edu.gh", "Welcome to DCIT 201!"));
        service.add(new PushNotification("tok_device_998877", "New lecture slides uploaded."));
        service.add(new EmailNotification("invalid-email", "Should fail."));

        System.out.println("--- SENDING NOTIFICATION ---");

        double totalCost = service.sendAll();
        System.out.printf(Locale.US, "Total valid notification cost: GHS %.2f%n", totalCost);

        System.out.println("--- SCHEDULING NOTIFICATION ---");
        service.scheduleAll("2026-12-25 08:00");
    }
}
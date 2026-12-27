// Name: Daniel Darko

// ID: 22459564

// Question 4 - Abstraction

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567",
                "Your exam timetable is out. Please check the student portal for your full schedule."));
        service.add(new EmailNotification("kwame@university.edu",
                "Your results have been published. Please log in to check your grades for this semester."));
        service.add(new PushNotification("tok_abc123456789", "New assignment posted for CSC 202. Deadline is Friday."));

        service.add(new SmsNotification("12345", "This SMS has an invalid number and should fail."));

        String longSms = "Dear student, this is a reminder that your final project presentation is scheduled for next week. "
                + "Please make sure your slides are ready, your report is printed, and you arrive at least 15 minutes early for setup.";
        service.add(new SmsNotification("0209876543", longSms));
       
         // Notification bad = new Notification("0241234567", "Hello");
        
         System.out.println("=== Sending All ===");
        double total = service.sendAll();
        System.out.println("Total Cost: GHS " + total);

        System.out.println("\n=== Scheduling All ===");
        service.scheduleAll("2026-12-28 09:00");
    }
}
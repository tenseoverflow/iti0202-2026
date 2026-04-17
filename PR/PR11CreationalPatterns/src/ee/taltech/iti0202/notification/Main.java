package ee.taltech.iti0202.notification;

import ee.taltech.iti0202.notification.channel.ChannelFactory;
import ee.taltech.iti0202.notification.channel.MessageChannel;
import ee.taltech.iti0202.notification.client.EmailClient;
import ee.taltech.iti0202.notification.client.SmsClient;
import ee.taltech.iti0202.notification.message.Email;
import ee.taltech.iti0202.notification.message.Priority;

/**
 * Main class for testing basic functionality of the notification system.
 */
public class Main {

    /**
     * Entry point.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        // === 1. Builder ===
        System.out.println("=== Builder ===");

        Email email = Email.builder()
                .to("student@taltech.ee")
                .subject("Welcome")
                .body("Hello from the notification system!")
                .priority(Priority.HIGH)
                .cc("dean@taltech.ee")
                .html(true)
                .build();

        System.out.println(email);
        System.out.println("To: " + email.getTo());                 // To: student@taltech.ee
        System.out.println("Subject: " + email.getSubject());       // Subject: Welcome
        System.out.println("Priority: " + email.getPriority());     // Priority: HIGH
        System.out.println("CC: " + email.getCc());                 // CC: [dean@taltech.ee]
        System.out.println("From: " + email.getFrom());             // From: noreply@taltech.ee
        System.out.println();

        // === 2. Factory ===
        System.out.println("=== Factory ===");

        MessageChannel emailChannel = ChannelFactory.getChannel("EMAIL");
        System.out.println("Channel type: " + emailChannel.getChannelType());   //  Channel type: EMAIL
        emailChannel.send("test@taltech.ee", "Test message via factory");
        // Logs should show: INFO: Sending email to test@taltech.ee: Test message via factory

        MessageChannel smsChannel = ChannelFactory.getChannel("sms");
        System.out.println("Channel type: " + smsChannel.getChannelType());     // Channel type: SMS
        smsChannel.send("+37255512345", "Test SMS via factory");
        // Logs should show: INFO: Sending SMS to +37255512345: Test SMS via factory

        System.out.println();

        // === 3. Factory Method ===
        System.out.println("=== Factory Method ===");

        EmailClient emailClient = new EmailClient();
        emailClient.setPriority(Priority.URGENT);
        emailClient.addCc("manager@taltech.ee");
        emailClient.sendNotification("student@taltech.ee", "Your assignment has been graded.");
        // Logs should show: INFO: Sending email to student@taltech.ee: <html><body><p>Your assignment...

        SmsClient smsClient = new SmsClient();
        smsClient.sendNotification("+37255512345", "Grade: 5");
        // Logs should show: INFO: Sending SMS to +37255512345: Grade: 5

        // SMS strips HTML and truncates
        smsClient.sendNotification("+37255500000", "<b>Important:</b> " + "A".repeat(200));
        // Logs should show: INFO: Sending SMS to +37255500000: Important: AAAAAAAAAAAAAAAAAAAAAAAAAAAAA...
    }
}

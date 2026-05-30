package airlinemanagementsystem;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;
import javax.swing.JOptionPane;

public class SendEmail {

    public static void send(String toEmail, String messageText) {

        
        final String fromEmail = "mrabinarayan43@gmail.com";

      
        final String password = "uoopqmkupoiltijo"; 

        try {
            // 🔹 SMTP SETTINGS
            Properties props = new Properties();
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true");
            props.put("mail.smtp.host", "smtp.gmail.com");
            props.put("mail.smtp.port", "587");

            // 🔹 SESSION
            Session session = Session.getInstance(props,
                new Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(fromEmail, password);
                    }
                });

            // 🔹 ENABLE DEBUG (optional but useful)
            session.setDebug(true);

            // 🔹 EMAIL MESSAGE
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(fromEmail));
            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(toEmail)
            );

            message.setSubject("✈️ Airline System Notification");
            message.setText(messageText);

            //  SEND EMAIL
            Transport.send(message);

            //  SUCCESS POPUP
            JOptionPane.showMessageDialog(null, "Email Sent Successfully ✅");

        } catch (Exception e) {
            e.printStackTrace();

            //  ERROR POPUP
            JOptionPane.showMessageDialog(null, "Email Failed ❌\n" + e.getMessage());
        }
    }

    // 🔹 TEST METHOD
    public static void main(String[] args) {
        send("mrabinarayan43@gmail.com", "Test Email from Airline System ✈️");
    }
}
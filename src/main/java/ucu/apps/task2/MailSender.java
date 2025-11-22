package ucu.apps.task2;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.util.Properties;

public class MailSender {

    private static final String HOST = "smtp.gmail.com";
    private static final int PORT = 587;
    private static final String USER = "example@gmail.com";
    private static final String PASSWORD = "password";
    // password is genarated in google account

    public void sendMail(MailInfo mailInfo) {
        Client client = mailInfo.getClient();

        Properties props = new Properties();
        props.put("mail.smtp.host", HOST);
        props.put("mail.smtp.port", PORT);
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(props,
                new Authenticator() {
                    @Override
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(USER, PASSWORD);
                    }
                });

        try {
            Message msg = new MimeMessage(session);
            msg.setFrom(new InternetAddress(USER));
            msg.setRecipient(Message.RecipientType.TO,
                    new InternetAddress(client.getEmail()));
            msg.setSubject("Notification");
            msg.setText(mailInfo.generate());

            Transport.send(msg);
            System.out.println("Email sent to: " + client.getEmail());
        } catch (MessagingException e) {
            System.out.println("Failed sending to: " + client.getEmail());
            e.printStackTrace();
        }
    }
}

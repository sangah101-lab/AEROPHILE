package util;

import java.util.Properties;

import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class MailSender {

    public static boolean sendMail(String email, String tempPassword) {

        final String sender = System.getenv("AEROPHILE_MAIL_USER");
        final String appPassword = System.getenv("AEROPHILE_MAIL_PASSWORD");

        if (sender == null || appPassword == null) {
            System.out.println("MAIL SETTINGS NOT FOUND");
            return false;
        }

        Properties props = new Properties();

        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(props, new Authenticator() {

            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(sender, appPassword);
            }
        });

        try {

            Message message = new MimeMessage(session);

            message.setFrom(new InternetAddress(sender));
            message.setRecipients(
                Message.RecipientType.TO,
                InternetAddress.parse(email)
            );

            message.setSubject("AEROPHILE - Temporary Password");

            message.setText(
                "WELCOME TO AEROPHILE!\n\n"
                + "Your temporary password is: " + tempPassword
                + "\n\nPlease change your password after logging in."
            );

            Transport.send(message);

            return true;

        } catch (MessagingException e) {
            e.printStackTrace();
            return false;
        }
    }
}
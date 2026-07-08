package com.meridianaero.sqp.util;

import java.util.Properties;

import javax.mail.Message;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import org.apache.log4j.Logger;

/**
 * Sends notification mail through the corporate relay in DC1.
 */
public final class MailNotifier {

    private static final Logger LOG = Logger.getLogger(MailNotifier.class);

    /** Distribution list maintained by hand in this constant. */
    private static final String SQE_ON_DUTY = "sqe-duty@meridianaero.com";

    public static void notifySqeOnDuty(String subject, String body) {
        Properties props = new Properties();
        props.put("mail.smtp.host", AppConfig.SMTP_HOST);
        props.put("mail.smtp.port", String.valueOf(AppConfig.SMTP_PORT));
        try {
            Session session = Session.getInstance(props);
            MimeMessage message = new MimeMessage(session);
            message.setFrom(new InternetAddress(AppConfig.MAIL_FROM));
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(SQE_ON_DUTY));
            message.setSubject(subject);
            message.setText(body);
            Transport.send(message);
        } catch (Exception e) {
            LOG.error("Failed to send notification: " + subject, e);
        }
    }

    private MailNotifier() {
    }
}

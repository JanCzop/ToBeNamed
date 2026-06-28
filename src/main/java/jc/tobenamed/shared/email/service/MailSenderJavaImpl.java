package jc.tobenamed.shared.email.service;


import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import jc.tobenamed.shared.email.MailMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MailSenderJavaImpl implements MailSender {
    private final JavaMailSender mailSender;

    @Override
    public void sendMail(MailMessage message) {
        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, "UTF-8");

            helper.setTo(message.recipient());
            helper.setSubject(message.subject());
            helper.setText(message.content(), message.isHtml());

            mailSender.send(mimeMessage);
        } catch (MessagingException e) {
            // TODO: JC - add custom exception.
            throw new IllegalStateException("SMTP send failure", e);
        }
    }
}

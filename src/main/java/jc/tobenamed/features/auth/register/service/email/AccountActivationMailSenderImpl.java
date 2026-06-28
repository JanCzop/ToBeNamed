package jc.tobenamed.features.auth.register.service.email;

import jc.tobenamed.shared.email.builder.ActivationLinkMessageBuilder;
import jc.tobenamed.shared.email.builder.MailTemplateProvider;
import jc.tobenamed.shared.email.builder.MailType;
import jc.tobenamed.shared.email.service.MailSender;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
@RequiredArgsConstructor
public class AccountActivationMailSenderImpl implements AccountActivationMailSender {
    private final MailSender mailSender;
    private final MailTemplateProvider mailTemplateProvider;

    private void send(String email, String token, String baseUrl, MailType type, Locale locale) {
        mailSender.sendMail(
                ActivationLinkMessageBuilder.builder()
                        .recipient(email)
                        .baseUrl(baseUrl)
                        .link(token)
                        .template(mailTemplateProvider.getTemplate(type, locale))
                        .build()
                        .buildMailMessage()
        );
    }

    @Override
    public void sendActivation(String email, String token, String baseUrl, Locale locale) {
        send(email, token, baseUrl, MailType.ACTIVATION, locale);
    }

    @Override
    public void resendActivation(String email, String token, String baseUrl, Locale locale) {
        send(email, token, baseUrl, MailType.RESEND, locale);
    }
}

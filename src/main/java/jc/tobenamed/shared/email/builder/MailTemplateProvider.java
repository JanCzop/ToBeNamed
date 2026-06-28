package jc.tobenamed.shared.email.builder;

import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Component;
import java.util.Locale;

@Component
@RequiredArgsConstructor
// TODO: Move magic strings to static
public class MailTemplateProvider {

    private final MessageSource mailSource;

    public EmailTemplate getTemplate(MailType type, Locale locale) {
        String baseKey = "app.mail." + type.name().toLowerCase();
        String subject = mailSource.getMessage(baseKey + ".subject", null, locale);
        String content = mailSource.getMessage(baseKey + ".content", null, locale);

        return new EmailTemplate(subject, content);
    }

    @Getter
    @Builder
    public static class EmailTemplate {
        private final String subject;
        private final String content;
    }
}

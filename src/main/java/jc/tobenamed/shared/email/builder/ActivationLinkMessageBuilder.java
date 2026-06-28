package jc.tobenamed.shared.email.builder;

import jc.tobenamed.shared.email.MailMessage;
import lombok.Builder;

@Builder
public class ActivationLinkMessageBuilder {
    private final String recipient;
    private final MailTemplateProvider.EmailTemplate template;
    private final String baseUrl;
    private final String link;

    public MailMessage buildMailMessage() {
        String fullUrl = baseUrl + link;
        String content = template.getContent().formatted(fullUrl);

        return MailMessage.builder()
                .recipient(recipient)
                .subject(template.getSubject())
                .content(content)
                .isHtml(true)
                .build();
    }
}

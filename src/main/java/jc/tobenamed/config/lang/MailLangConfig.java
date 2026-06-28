package jc.tobenamed.config.lang;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ResourceBundleMessageSource;

@Configuration
public class MailLangConfig {

    @Bean(name = "mailSource")
    public ResourceBundleMessageSource mailSource() {
        ResourceBundleMessageSource mailSource = new ResourceBundleMessageSource();

        mailSource.setBasename("properties/mail/mail");

        mailSource.setDefaultEncoding("UTF-8");
        return mailSource;
    }
}

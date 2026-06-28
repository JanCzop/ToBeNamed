package jc.tobenamed.features.auth.register.service.email;

import java.util.Locale;

public interface AccountActivationMailSender {
    void sendActivation(String email, String token, String baseUrl, Locale locale);
    void resendActivation(String email, String token, String baseUrl, Locale locale);
}

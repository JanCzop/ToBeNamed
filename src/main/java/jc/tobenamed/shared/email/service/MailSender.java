package jc.tobenamed.shared.email.service;

import jc.tobenamed.shared.email.MailMessage;

public interface MailSender {
    void sendMail(MailMessage message);
}

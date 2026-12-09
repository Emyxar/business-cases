package ru.emyxar.signup.email.verify.by.link.services;

import ru.emyxar.signup.email.verify.by.link.dto.RedisMailDto;

public interface MailService {
    void send(String emailTo, String subject, String htmlContent, RedisMailDto mailDto);
}

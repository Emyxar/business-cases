package ru.emyxar.signup.email.verify.by.link.dto;

public record RedisMailDto(String key, String value, Long ttl) { }

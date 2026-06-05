package com.dd.utility;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.springframework.stereotype.Component;

@Component
public class BadgeIdentifierGenerator {
    private static final String PREFIX = "BDG-";
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS");

    public String generateUniqueBadgeNumber() {
        return PREFIX + LocalDateTime.now().format(FORMATTER);
    }
}
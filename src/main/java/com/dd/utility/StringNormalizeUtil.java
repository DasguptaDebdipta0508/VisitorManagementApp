package com.dd.utility;

import java.util.Locale;

import org.springframework.stereotype.Component;

@Component
public class StringNormalizeUtil {

    
    public String toTrimmedUpperCase(String input, String exceptionMessage) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException(exceptionMessage != null ? exceptionMessage : "Input value cannot be empty");
        }
        return input.trim().toUpperCase(Locale.ROOT);
    }
    
    public String toTrimmedLowerCase(String input, String exceptionMessage) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException(exceptionMessage != null ? exceptionMessage : "Input value cannot be empty");
        }
        return input.trim().toLowerCase(Locale.ROOT);
    }
    
   
    public String toTrimmedUpperCase(String input) {
        return toTrimmedUpperCase(input, "Value cannot be empty or null");
    }
    
    public String toTrimmedLowerCase(String input) {
        return toTrimmedLowerCase(input, "Value cannot be empty or null");
    }
}
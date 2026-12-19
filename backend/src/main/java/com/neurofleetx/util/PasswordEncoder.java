package com.neurofleetx.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

@Component
public class PasswordEncoder {

    private static final String LEGACY_PREFIX = "encoded_";

    private final BCryptPasswordEncoder bcrypt = new BCryptPasswordEncoder();

    public String encode(String rawPassword) {
        return bcrypt.encode(rawPassword);
    }

    public boolean matches(String rawPassword, String encodedPassword) {
        if (rawPassword == null || encodedPassword == null || encodedPassword.isEmpty()) {
            return false;
        }
        if (isLegacyHash(encodedPassword)) {
            byte[] expected = (LEGACY_PREFIX + rawPassword).getBytes(StandardCharsets.UTF_8);
            return MessageDigest.isEqual(expected, encodedPassword.getBytes(StandardCharsets.UTF_8));
        }
        try {
            return bcrypt.matches(rawPassword, encodedPassword);
        } catch (IllegalArgumentException e) {
            // Stored value is not a valid BCrypt hash (for example a placeholder).
            return false;
        }
    }

    public boolean isLegacyHash(String storedPassword) {
        return storedPassword != null && storedPassword.startsWith(LEGACY_PREFIX);
    }
}

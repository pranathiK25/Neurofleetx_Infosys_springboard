package com.neurofleetx.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PasswordEncoderTest {

    private final PasswordEncoder passwordEncoder = new PasswordEncoder();

    @Test
    void encodeProducesBcryptHashWithoutRawPassword() {
        String hash = passwordEncoder.encode("Secret123!");

        assertTrue(hash.startsWith("$2a$") || hash.startsWith("$2b$") || hash.startsWith("$2y$"));
        assertFalse(hash.contains("Secret123!"));
        assertFalse(passwordEncoder.isLegacyHash(hash));
    }

    @Test
    void encodeUsesRandomSalt() {
        String first = passwordEncoder.encode("Secret123!");
        String second = passwordEncoder.encode("Secret123!");

        assertNotEquals(first, second);
        assertTrue(passwordEncoder.matches("Secret123!", first));
        assertTrue(passwordEncoder.matches("Secret123!", second));
    }

    @Test
    void matchesReturnsFalseForWrongPassword() {
        String hash = passwordEncoder.encode("Secret123!");

        assertFalse(passwordEncoder.matches("Wrong123!", hash));
    }

    @Test
    void matchesReturnsFalseForNullAndMalformedValues() {
        assertFalse(passwordEncoder.matches(null, passwordEncoder.encode("Secret123!")));
        assertFalse(passwordEncoder.matches("Secret123!", null));
        assertFalse(passwordEncoder.matches("Secret123!", ""));
        assertFalse(passwordEncoder.matches("Secret123!", "$2a$10$YourHashedPasswordHere"));
    }

    @Test
    void matchesSupportsLegacyHashes() {
        String legacy = "encoded_Secret123!";

        assertTrue(passwordEncoder.isLegacyHash(legacy));
        assertTrue(passwordEncoder.matches("Secret123!", legacy));
        assertFalse(passwordEncoder.matches("Wrong123!", legacy));
    }
}

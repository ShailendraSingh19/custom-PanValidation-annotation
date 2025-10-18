package com.example.pan_validation.validation;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PANValidatorTest {

    private final PANValidator validator = new PANValidator();

    @Test
    @DisplayName("valid PAN should be accepted")
    void validPAN() {
        assertTrue(validator.isValid("ABCDE1234F", null));
        assertTrue(validator.isValid("AAAAA0000Z", null));
    }

    @Test
    @DisplayName("null or empty PAN should be rejected")
    void nullOrEmptyPAN() {
        assertFalse(validator.isValid(null, null));
        assertFalse(validator.isValid("", null));
    }

    @Test
    @DisplayName("invalid PAN formats should be rejected")
    void invalidPANs() {
        assertFalse(validator.isValid("abcde1234f", null)); // lowercase
        assertFalse(validator.isValid("ABCDE12345", null)); // last char digit
        assertFalse(validator.isValid("ABCD1234F", null)); // first part length 4
        assertFalse(validator.isValid("ABCDE123F", null)); // middle digits length wrong
        assertFalse(validator.isValid("ABCDE12F", null)); // too short
    }
}

package com.airtribe.learntrack.util;

import com.airtribe.learntrack.exception.InvalidInputException;


public class InputValidator {

    public static void validateString(String input, String fieldName) throws InvalidInputException {
        if (input == null || input.trim().isEmpty()) {
            throw new InvalidInputException(fieldName + " cannot be empty or blank.");
        }
    }

    public static void validateEmail(String email) throws InvalidInputException {
        validateString(email, "Email");
        String trimmed = email.trim();
        if (!trimmed.contains("@") || !trimmed.contains(".")) {
            throw new InvalidInputException("Invalid email format: " + email);
        }
    }

    public static void validatePositiveId(int id, String idName) throws InvalidInputException {
        if (id <= 0) {
            throw new InvalidInputException(idName + " must be a positive number.");
        }
    }

    public static void validatePositiveNumber(int value, String fieldName) throws InvalidInputException {
        if (value <= 0) {
            throw new InvalidInputException(fieldName + " must be greater than zero.");
        }
    }
}

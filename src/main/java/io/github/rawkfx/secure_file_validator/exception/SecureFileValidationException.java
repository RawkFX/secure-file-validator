package io.github.rawkfx.secure_file_validator.exception;

/**
 * Exception thrown when a file fails the secure file validation checks.
 */
public class SecureFileValidationException extends RuntimeException {
    /**
     * @param message the exception message.
     */
    public SecureFileValidationException(String message) {
        super(message);
    }
}
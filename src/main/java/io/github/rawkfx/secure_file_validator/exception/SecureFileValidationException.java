package io.github.rawkfx.secure_file_validator.exception;

/**
 * Exception thrown when a file fails validation.
 */
/**
 * Exception thrown when a file fails validation.
 */
public class SecureFileValidationException extends RuntimeException {
    /**
     * @param message the exception message.
     */
    public SecureFileValidationException(String message) {
        super(message);
    }
}
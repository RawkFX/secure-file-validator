package io.github.rawkfx.secure_file_validator.annotation;

import io.github.rawkfx.secure_file_validator.validator.SecureFileValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

/**
 * Annotation marking a file field for secure validation
 * (size, MIME type, extension, and filename safety).
 * Validated by {@link SecureFileValidator}.
 */
@Target({ElementType.FIELD, ElementType.TYPE_USE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = SecureFileValidator.class)
@Documented
public @interface SecureFile {
    /**
     * Whether the file is required.
     *
     * @return true if required, false otherwise.
     */
    boolean required() default true;

    /**
     * Default validation message.
     *
     * @return the default message.
     */
    String message() default "Invalid file.";

    /**
     * Maximum allowed file size in megabytes.
     *
     * @return the max size in MB.
     */
    long maxSize() default 50;

    /**
     * Allowed MIME types.
     *
     * @return the allowed MIME types.
     */
    String[] allowedMimeTypes() default {};

    /**
     * Allowed file extensions.
     *
     * @return the allowed extensions.
     */
    String[] allowedExtensions() default {};

    /**
     * Custom message when the file is required but missing.
     *
     * @return the required message.
     */
    String requiredMessage() default "";

    /**
     * Custom message when the filename is unsafe.
     *
     * @return the unsafe filename message.
     */
    String unsafeFilenameMessage() default "";

    /**
     * Custom message when the file is empty.
     *
     * @return the empty file message.
     */
    String emptyMessage() default "";

    /**
     * Custom message when the file is too large.
     *
     * @return the too large message.
     */
    String tooLargeMessage() default "";

    /**
     * Custom message when the MIME type is invalid.
     *
     * @return the invalid MIME type message.
     */
    String invalidMimeTypeMessage() default "";

    /**
     * Custom message when the extension is invalid.
     *
     * @return the invalid extension message.
     */
    String invalidExtensionMessage() default "";

    /**
     * Validation groups.
     *
     * @return the groups.
     */
    Class<?>[] groups() default {};

    /**
     * Validation payload.
     *
     * @return the payload classes.
     */
    Class<? extends Payload>[] payload() default {};
}

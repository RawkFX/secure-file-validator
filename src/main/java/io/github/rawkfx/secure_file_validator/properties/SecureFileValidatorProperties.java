package io.github.rawkfx.secure_file_validator.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Configuration properties for the {@code secure-file-validator} prefix.
 * Holds the customizable validation messages.
 */
@ConfigurationProperties(prefix = "secure-file-validator")
public class SecureFileValidatorProperties {
    private Messages messages = new Messages();

    /**
     * Default constructor.
     */
    public SecureFileValidatorProperties() {
    }

    /**
     * Returns the messages configuration.
     *
     * @return the messages configuration.
     */
    public Messages getMessages() {
        return messages;
    }

    /**
     * Sets the messages configuration.
     *
     * @param messages the messages configuration to set.
     */
    public void setMessages(Messages messages) {
        this.messages = messages;
    }

    /**
     * Holds the customizable validation messages.
     */
    public static class Messages {
        /**
         * Default constructor.
         */
        public Messages() {
        }

        private String required = "File '{filename}' is required.";
        private String unsafeFilenameMessage = "File name '{filename}' contains unsafe characters.";
        private String empty = "File '{filename}' must not be empty.";
        private String tooLarge = "File '{filename}' exceeds the maximum allowed size.";
        private String invalidMimeType = "File '{filename}' MIME type is not allowed.";
        private String invalidExtension = "File '{filename}' extension is not allowed.";

        /**
         * Returns the required file message.
         *
         * @return the required file message.
         */
        public String getRequired() {
            return required;
        }

        /**
         * Sets the required file message.
         *
         * @param required the required file message.
         */
        public void setRequired(String required) {
            this.required = required;
        }

        /**
         * Returns the unsafe filename message.
         *
         * @return the unsafe filename message.
         */
        public String getUnsafeFilenameMessage() {
            return unsafeFilenameMessage;
        }

        /**
         * Sets the unsafe filename message.
         *
         * @param unsafeFilenameMessage the unsafe filename message.
         */
        public void setUnsafeFilenameMessage(String unsafeFilenameMessage) {
            this.unsafeFilenameMessage = unsafeFilenameMessage;
        }

        /**
         * Returns the empty file message.
         *
         * @return the empty file message.
         */
        public String getEmpty() {
            return empty;
        }

        /**
         * Sets the empty file message.
         *
         * @param empty the empty file message.
         */
        public void setEmpty(String empty) {
            this.empty = empty;
        }

        /**
         * Returns the too large file message.
         *
         * @return the too large file message.
         */
        public String getTooLarge() {
            return tooLarge;
        }

        /**
         * Sets the too large file message.
         *
         * @param tooLarge the too large file message.
         */
        public void setTooLarge(String tooLarge) {
            this.tooLarge = tooLarge;
        }

        /**
         * Returns the invalid MIME type message.
         *
         * @return the invalid MIME type message.
         */
        public String getInvalidMimeType() {
            return invalidMimeType;
        }

        /**
         * Sets the invalid MIME type message.
         *
         * @param invalidMimeType the invalid MIME type message.
         */
        public void setInvalidMimeType(String invalidMimeType) {
            this.invalidMimeType = invalidMimeType;
        }

        /**
         * Returns the invalid extension message.
         *
         * @return the invalid extension message.
         */
        public String getInvalidExtension() {
            return invalidExtension;
        }

        /**
         * Sets the invalid extension message.
         *
         * @param invalidExtension the invalid extension message.
         */
        public void setInvalidExtension(String invalidExtension) {
            this.invalidExtension = invalidExtension;
        }
    }
}

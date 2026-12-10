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
     * @return the messages configuration.
     */
    public Messages getMessages() {
        return messages;
    }

    /**
     * @param messages the messages configuration to set.
     */
    public void setMessages(Messages messages) {
        this.messages = messages;
    }

    /**
     * Holds the customizable validation messages.
     */
    public static class Messages {
        private String required = "File '{filename}' is required.";
        private String unsafeFilenameMessage = "File name '{filename}' contains unsafe characters.";
        private String empty = "File '{filename}' must not be empty.";
        private String tooLarge = "File '{filename}' exceeds the maximum allowed size.";
        private String invalidMimeType = "File '{filename}' MIME type is not allowed.";
        private String invalidExtension = "File '{filename}' extension is not allowed.";

        /**
         * @return the required file message.
         */
        public String getRequired() {
            return required;
        }

        /**
         * @param required the required file message.
         */
        public void setRequired(String required) {
            this.required = required;
        }

        /**
         * @return the unsafe filename message.
         */
        public String getUnsafeFilenameMessage() {
            return unsafeFilenameMessage;
        }

        /**
         * @param unsafeFilenameMessage the unsafe filename message.
         */
        public void setUnsafeFilenameMessage(String unsafeFilenameMessage) {
            this.unsafeFilenameMessage = unsafeFilenameMessage;
        }

        /**
         * @return the empty file message.
         */
        public String getEmpty() {
            return empty;
        }

        /**
         * @param empty the empty file message.
         */
        public void setEmpty(String empty) {
            this.empty = empty;
        }

        /**
         * @return the too large file message.
         */
        public String getTooLarge() {
            return tooLarge;
        }

        /**
         * @param tooLarge the too large file message.
         */
        public void setTooLarge(String tooLarge) {
            this.tooLarge = tooLarge;
        }

        /**
         * @return the invalid MIME type message.
         */
        public String getInvalidMimeType() {
            return invalidMimeType;
        }

        /**
         * @param invalidMimeType the invalid MIME type message.
         */
        public void setInvalidMimeType(String invalidMimeType) {
            this.invalidMimeType = invalidMimeType;
        }

        /**
         * @return the invalid extension message.
         */
        public String getInvalidExtension() {
            return invalidExtension;
        }

        /**
         * @param invalidExtension the invalid extension message.
         */
        public void setInvalidExtension(String invalidExtension) {
            this.invalidExtension = invalidExtension;
        }
    }
}

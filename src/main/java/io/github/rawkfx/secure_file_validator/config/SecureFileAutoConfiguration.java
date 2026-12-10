package io.github.rawkfx.secure_file_validator.config;

import io.github.rawkfx.secure_file_validator.handler.SecureFileExceptionHandler;
import io.github.rawkfx.secure_file_validator.properties.SecureFileValidatorProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

/**
 * Auto-configuration for the secure-file-validator library.
 * Enables configuration properties and imports Tika and exception handler configurations.
 */
@Configuration
@EnableConfigurationProperties(SecureFileValidatorProperties.class)
@Import({TikaAutoConfiguration.class, SecureFileExceptionHandler.class})
public class SecureFileAutoConfiguration {
}

package io.github.rawkfx.secure_file_validator.config;

import org.apache.tika.Tika;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Auto-configuration that registers a {@link org.apache.tika.Tika} bean
 * used for MIME type detection during file validation.
 */
@Configuration
public class TikaAutoConfiguration {
    /**
     * Default constructor.
     */
    public TikaAutoConfiguration() {
    }

    /**
     * Creates a new Tika instance used for MIME type detection.
     *
     * @return a new Tika instance used for MIME type detection.
     */
    @Bean
    public Tika tika() {
        return new Tika();
    }
}

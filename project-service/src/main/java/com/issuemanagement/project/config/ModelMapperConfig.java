package com.issuemanagement.project.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration class for ModelMapper bean.
 * Provides centralized ModelMapper configuration for entity-to-DTO mapping.
 */
@Configuration
public class ModelMapperConfig {

    /**
     * Create and configure ModelMapper bean.
     * Used for mapping entities to DTOs and vice versa.
     *
     * @return configured ModelMapper instance
     */
    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();
        // Configure mapping settings if needed
        modelMapper.getConfiguration()
            .setSkipNullEnabled(true);
        return modelMapper;
    }
}

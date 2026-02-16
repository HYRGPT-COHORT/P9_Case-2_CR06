package com.issuemanagement.issue.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Spring Configuration class for ModelMapper.
 * Configures and provides a ModelMapper bean for entity-to-DTO mapping.
 * ModelMapper is used throughout the application to convert between
 * entity objects and Data Transfer Objects (DTOs).
 */
@Configuration
public class ModelMapperConfig {

	/**
	 * Creates and configures a ModelMapper bean.
	 * Configuration: setSkipNullEnabled(true) ensures that null values
	 * in the source object are not mapped to the destination object,
	 * preserving existing values during partial updates.
	 *
	 * @return configured ModelMapper instance
	 */
	@Bean
	public ModelMapper modelMapper() {
		ModelMapper modelMapper = new ModelMapper();
		modelMapper.getConfiguration().setSkipNullEnabled(true);
		return modelMapper;
	}
}

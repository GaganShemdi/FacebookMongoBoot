package com.instagrammongoboot.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {
		@Bean
		public OpenAPI instagramjarOpenAPI() {
			return new OpenAPI().info(new Info().title("Instagram Mongo Spring Application")
					.description("CRUD Operations.")
					.version("1.0.0"));
		}
}

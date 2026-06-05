package com.dd.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// REMOVE: import io.swagger.v3.oas.annotations.info.Info; 
// ADD:
import io.swagger.v3.oas.models.info.Info; 
import io.swagger.v3.oas.models.OpenAPI;

@Configuration
public class OpenApiConfig {
	
	@Bean
	OpenAPI myOpenAPI() {
	    Info info = new Info()
	            .title("Visitor Management System API")
	            .version("1.0.0")
	            .description("This API exposes endpoints to manage Visitors, Employees, and Admin reports.");

	    return new OpenAPI().info(info);
	}
}
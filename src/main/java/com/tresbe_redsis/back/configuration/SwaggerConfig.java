package com.tresbe_redsis.back.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfig {
	
	@Bean
    OpenAPI customOpenAPI() {
        return new OpenAPI()
        		.info(new Info()
                        .title("Mi API en Spring Boot 3.4.5")
                        .version("v1")
                        .description("Documentación generada con Springdoc OpenAPI"));
    }

}

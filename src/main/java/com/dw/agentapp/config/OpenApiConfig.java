package com.dw.agentapp.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Value("${spring.application.name}")
    private String applicationName;

    @Bean
    public OpenAPI apiInfo() {
        return new OpenAPI()
            .info(new Info()
                .title(applicationName + " API")
                .description(applicationName + " REST API documentation")
                .version("0.0.1")
                .contact(new Contact()
                    .name("Dataworkz")
                    .url("https://dataworkz.com")
                    .email("support@dataworkz.com")));
    }
}

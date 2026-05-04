package com.blockchain.payment.api.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        final String securitySchemeName = "Bearer Authentication";
        return new OpenAPI()
                .addSecurityItem(new SecurityRequirement().addList(securitySchemeName))
                .components(new Components()
                        .addSecuritySchemes(securitySchemeName,
                                new SecurityScheme()
                                        .name(securitySchemeName)
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                        )
                )
                .info(new Info()
                        .title("Blockchain Payment Service API")
                        .version("1.0.0")
                        .description("Professional Enterprise Backend for Blockchain Payments.\n\n" +
                                "This API provides secure user management, transaction processing, and " +
                                "integrations with Hedera (Hiero) and Ethereum (Solidity).\n\n" +
                                "### Features:\n" +
                                "* **JWT Authentication**: Secure all endpoints with Bearer tokens.\n" +
                                "* **Transaction Management**: Audit-ready payment records.\n" +
                                "* **Blockchain Integration**: Hedera SDK and Solidity support.")
                        .contact(new Contact()
                                .name("Enterprise Support")
                                .email("support@blockchain-payment.com"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")));
    }
}

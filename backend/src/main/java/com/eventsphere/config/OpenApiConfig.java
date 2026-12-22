package com.eventsphere.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI eventSphereOpenApi() {
        final String bearer = "bearerAuth";
        return new OpenAPI()
            .info(new Info()
                .title("EVENTSPHERE Enterprise Event and Community Management API")
                .version("1.0.0")
                .description("Event discovery, concurrent ticket booking, opaque QR check-in, community discussions, volunteer management, sandbox payments, and certificates."))
            .addSecurityItem(new SecurityRequirement().addList(bearer))
            .components(new Components().addSecuritySchemes(bearer,
                new SecurityScheme().name(bearer).type(SecurityScheme.Type.HTTP).scheme("bearer").bearerFormat("JWT")));
    }
}

package org.example.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info().title("Course Service"))
                .addSecurityItem(new SecurityRequirement().addList("Custom Header"))
                .addSecurityItem(new SecurityRequirement().addList("Basic Auth"))
                .components(new Components()
                        .addSecuritySchemes("Basic Auth", new SecurityScheme()
                                .name("Basic Auth")
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("basic")
                        )
                        .addSecuritySchemes("Custom Header", new SecurityScheme()
                                .name("Custom Header")
                                .type(SecurityScheme.Type.APIKEY)
                                .in(SecurityScheme.In.HEADER)
                                .name("x-validation-report")
                        )
                );
    }


}



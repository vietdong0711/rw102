package com.vti.testing_system.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.stereotype.Component;

@Component
@SecurityScheme(
        name = "JWT auth",
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",
        bearerFormat = "JWT",
        in = SecuritySchemeIn.HEADER
)
@OpenAPIDefinition(
        security = {@SecurityRequirement(name = "Bearer Authentication")}
)
public class OpenAPIConfig {

    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Testing System")
                        .version("1.0")
                        .description("APIdocument")
                        .contact(new Contact()
                                .email("contact@vti.com")
                                .name("VTI")
                                .url("https://vtiacademy.edu.vn/")
                        )
                );
    }
}

package com.gabriel.campus_anakaton.config.swagger;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Swagger {


    @Bean
    public OpenAPI openAPI() {

        final String securityScheme = "bearerAuth";

       return new OpenAPI()
               .info(new Info()
                       .title("Evento Anakaton")
                       .description("Sistema de eventos academicos desenvolvido com api")
                       .version("v3.0.0")
                       .contact(new Contact()
                               .name("Gabriel")
                               .email("gabriel.lv.lucas@gmail.com")))

               .addSecurityItem(new SecurityRequirement()
                       .addList(securityScheme))
               .components(new Components()
                       .addSecuritySchemes(securityScheme, new SecurityScheme()
                               .name(securityScheme)
                               .type(SecurityScheme.Type.HTTP)
                               .scheme("bearer")
                               .bearerFormat("JWT")));
    }
}

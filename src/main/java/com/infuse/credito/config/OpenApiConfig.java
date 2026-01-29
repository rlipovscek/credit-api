package com.infuse.credito.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI creditoOpenAPI() {
        return new OpenAPI()
                .info(buildInfo())
                .servers(buildServers());
    }

    private Info buildInfo() {
        return new Info()
                .title("API de Consulta de Créditos")
                .description(
                        "API REST responsável pela consulta de créditos constituídos, " +
                                "permitindo buscas por número do crédito ou NFS-e."
                )
                .version("v1")
                .contact(new Contact()
                        .name("Infuse")
                        .email("contato@infuse.com.br")
                        .url("https://www.infuse.com.br")
                )
                .license(new License()
                        .name("Apache License 2.0")
                        .url("https://www.apache.org/licenses/LICENSE-2.0.html")
                );
    }

    private List<Server> buildServers() {
        return List.of(
                new Server()
                        .url("http://localhost:8080/api")
                        .description("Ambiente Local"),
                new Server()
                        .url("https://api.infuse.com.br")
                        .description("Ambiente de Produção")
        );
    }
}

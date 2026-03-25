package org.lablink.integration.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

/**
 * Класс определяющий apiclient для отправки запросов к публичным API
 */
@Configuration
public class ClientConfig {

    @Bean
    public RestClient orcidClient() {
        return RestClient.builder()
                .baseUrl("https://pub.orcid.org/v3.0")
                .defaultHeader("Accept", "application/json")
                .requestInterceptor((request, body, execution) -> {
                    System.out.println("========================================");
                    System.out.println("ACTUAL URL: " + request.getURI());
                    System.out.println("HEADERS: " + request.getHeaders());
                    System.out.println("========================================");

                    return execution.execute(request, body);
                })
                .build();
    }

    @Bean
    public RestClient openAlexClient() {
        return RestClient.builder()
                .baseUrl("https://api.openalex.org")
                .defaultHeader("Accept", "application/json")
                .build();
    }

    @Bean
    public RestClient crossRefClient() {
        return RestClient.builder()
                .baseUrl("https://api.crossref.org")
                .defaultHeader("User-Agent", "LabLink/1.0 (mailto:admin@lablink.org)")
                .build();
    }
}

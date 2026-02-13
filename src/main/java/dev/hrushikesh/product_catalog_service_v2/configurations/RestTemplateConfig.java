package dev.hrushikesh.product_catalog_service_v2.configurations;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestTemplateConfig {

    /*
     In configurations, we tell spring to create some library object and keep it  and manage its lifecycle
    */

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}

package config;

// используется для:
//отправки HTTP-запросов
//вызова внешних API
//получения JSON
//отправки POST/GET/PUT/DELETE

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestTemplateConfig {

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}

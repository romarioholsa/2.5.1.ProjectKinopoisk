package client;

import DTO.FilmRequestDto;
import DTO.FilmResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class KinopoiskClient {

    private final RestTemplate restTemplate;

    @Value("${kinopoisk.api.key}")
    private String apiKey;

    @Value("${kinopoisk.url}")
    private String url;

    public FilmResponseDto searchFilms(FilmRequestDto request) {

        HttpHeaders headers = new HttpHeaders();
        headers.set("X-API-KEY", apiKey);

        HttpEntity<?> entity = new HttpEntity<>(headers);

        String fullUrl = url + "?keyword=" + request.getKeyword();

        ResponseEntity<FilmResponseDto> response =
                restTemplate.exchange(
                        fullUrl,
                        HttpMethod.GET,
                        entity,
                        FilmResponseDto.class
                );

        return response.getBody();
    }
}

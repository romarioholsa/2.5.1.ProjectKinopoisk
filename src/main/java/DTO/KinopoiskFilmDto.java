package DTO;

// Этот класс:
/*
Описывает структуру фильма из внешнего API
Используется для десериализации JSON
Мапит ratingKinopoisk → rating
Изолирует внешний API от базы данных
 */
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class KinopoiskFilmDto {

    @JsonProperty("kinopoiskId")
    private Integer kinopoiskId;  // совпадает с API

    private String nameRu;
    private String nameOriginal;
    private Integer year;

    @JsonProperty("ratingKinopoisk")
    private Double rating;  // маппим API ratingKinopoisk в rating

    private String description;
}
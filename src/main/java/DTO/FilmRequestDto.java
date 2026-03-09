package DTO;

// Этот класс нужен для :
/*Приёма параметров поиска
Передачи данных в сервис
Формирования запроса во внешний API
Разделения слоёв (Controller ≠ Entity)
 */

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class FilmRequestDto {

    private Integer countries;
    private Integer genres;
    private String keyword;
    private String order;
    private Integer yearFrom;
    private Integer yearTo;
    private Double ratingFrom;
    private Double ratingTo;
    private Integer page;
}

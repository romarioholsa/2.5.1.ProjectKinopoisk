package DTO;

// Этот класс нужен для :
/*
Приёма JSON от внешнего API
Хранения списка фильмов
Передачи данных в сервис
Изоляции внешнего формата от внутренней модели
 */

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class FilmResponseDto {
    private List<KinopoiskFilmDto> items;

}

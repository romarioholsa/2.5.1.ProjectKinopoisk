package service;

// Сервис содержит бизнес-логику
/*
Разделение DTO и Entity
Проверка дубликатов от лишних записей

 */
import DTO.FilmRequestDto;
import DTO.FilmResponseDto;
import DTO.KinopoiskFilmDto;
import client.KinopoiskClient;
import entity.Film;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import repository.FilmRepository;

@Service
@RequiredArgsConstructor
public class KinopoiskImportService {

    private final KinopoiskClient kinopoiskClient;
    private final FilmRepository filmRepository;

    public void importFilms(FilmRequestDto request) {

        // Получаем список фильмов из Kinopoisk через клиента
        FilmResponseDto response = kinopoiskClient.searchFilms(request);

        // Если ничего не пришло — выходим
        if (response == null || response.getItems() == null || response.getItems().isEmpty()) {
            return;
        }

        // Проходим по каждому фильму и сохраняем, если его ещё нет в БД
        for (KinopoiskFilmDto dto : response.getItems()) {

            // Проверка дубликатов по kinopoiskId
            if (!filmRepository.existsByFilmId(dto.getKinopoiskId())) {

                // Создаём сущность Film и маппим поля DTO-Entity
                Film film = Film.builder()
                        .filmId(dto.getKinopoiskId())
                        .filmName(dto.getNameRu())
                        .year(dto.getYear())
                        .rating(dto.getRating())
                        .description(dto.getDescription())
                        .build();

                // Сохраняем в базу
                filmRepository.save(film);
            }
        }
    }
}
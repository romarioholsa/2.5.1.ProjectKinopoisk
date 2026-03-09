package repository;

// Этот репозиторий нужен для :
/*
CRUD операции с сущностью Film
Динамические запросы через Specification
Проверка существования фильма по filmId
Интеграция с сервисами (FilmService, KinopoiskImportService)
 */
import entity.Film;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface FilmRepository extends JpaRepository<Film, Integer>, JpaSpecificationExecutor<Film> {

    boolean existsByFilmId(Integer filmId);
}
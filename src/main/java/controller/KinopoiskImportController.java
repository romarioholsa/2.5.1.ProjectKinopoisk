package controller;
// Этот контроллер делегирует работу Сервису, возвращает HTTP - ответ
import DTO.FilmRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import service.KinopoiskImportService;

@RestController
@RequestMapping("/api/v2/films")
@RequiredArgsConstructor
public class KinopoiskImportController {

    private final KinopoiskImportService importService;

    @PostMapping("/import")
    public ResponseEntity<String> importFilms(@RequestBody FilmRequestDto request) {

        importService.importFilms(request);
        return ResponseEntity.ok("Films imported successfully");
    }
}

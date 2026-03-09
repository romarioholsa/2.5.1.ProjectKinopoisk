package controller;

// Этот контроллер делегирует работу сервису, обрабатывает ошибки
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import service.ReportService;

@RestController
@RequestMapping("/api/v2/films")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/report")
    public ResponseEntity<String> generateReport(
            @RequestParam String format,
            @RequestParam String email
    ) {
        try {
            // Этот метод может:
            //Получить фильмы из базы
            //Сформировать отчёт (PDF / CSV / Excel)
            //Отправить его на email
            //Или сохранить файл
            reportService.sendReport(format, email);
            return ResponseEntity.ok("Report successfully sent to " + email);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("Unsupported format");
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body("Error while generating report");
        }
    }
}

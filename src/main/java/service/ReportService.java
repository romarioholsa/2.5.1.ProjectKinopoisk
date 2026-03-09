package service;

/*
 Берёт все фильмы из базы
 Генерирует отчёт в CSV или XML
 Отправляет отчёт на указанный email
 Бизнес-логика изолирована от контроллера
 */

import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import entity.Film;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import repository.FilmRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final FilmRepository filmRepository;
    private final JavaMailSender mailSender;

    public void sendReport(String format, String email) throws Exception {

        List<Film> films = filmRepository.findAll();

        String content;
//Генерация отчёта в нужном формате:
        switch (format.toLowerCase()) {
            case "csv" -> content = generateCsv(films);
            case "xml" -> content = generateXml(films);
            default -> throw new IllegalArgumentException("Unsupported format");
        }

        sendEmail(email, content, format);
    }

    private String generateCsv(List<Film> films) {

        StringBuilder sb = new StringBuilder();
        sb.append("id,filmId,filmName,year,rating,description\n");

        for (Film film : films) {
            sb.append(film.getId()).append(",")
                    .append(film.getFilmId()).append(",")
                    .append(film.getFilmName()).append(",")
                    .append(film.getYear()).append(",")
                    .append(film.getRating()).append(",")
                    .append(film.getDescription()).append("\n");
        }

        return sb.toString();
    }

    private String generateXml(List<Film> films) throws Exception {

        XmlMapper xmlMapper = new XmlMapper();
        return xmlMapper.writeValueAsString(films);
    }

    private void sendEmail(String to, String content, String format) throws Exception {

        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);

        helper.setTo(to);
        helper.setSubject("Films report");
        helper.setText("Report attached");

        helper.addAttachment(
                "films." + format,
                new ByteArrayResource(content.getBytes())
        );

        mailSender.send(message);
    }
}
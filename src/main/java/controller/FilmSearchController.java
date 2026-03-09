package controller;

// Этот контроллер :
// Делает динамический поиск
// Поддерживает фильтрацию
// Поддерживает пагинацию
// Поддерживает сортировку
import entity.Film;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.bind.annotation.*;
import repository.FilmRepository;

import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v2/films")
@RequiredArgsConstructor
public class FilmSearchController {

    private final FilmRepository filmRepository;

    @GetMapping
    public Page<Film> search(
            @RequestParam(required = false) String filmName,
            @RequestParam(required = false) Integer year,
            @RequestParam(required = false) Double rating,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "filmName") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(Sort.Direction.fromString(sortDir), sortBy)
        );

        // Динамическая фильтрация прямо в контроллере
        Specification<Film> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filmName != null && !filmName.isEmpty()) {
                predicates.add(cb.like(cb.lower(root.get("filmName")), "%" + filmName.toLowerCase() + "%"));
            }
            if (year != null) {
                predicates.add(cb.equal(root.get("year"), year));
            }
            if (rating != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("rating"), rating));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };

        return filmRepository.findAll(spec, pageable);
    }
}
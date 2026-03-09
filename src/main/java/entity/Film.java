package entity;


// Этот класс нужен для :
/*
Предоставление таблицы для БД
Сохранение данных
Загрузка данных
Связей между таблицами
 */
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "films")
public class Film {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "film_id", unique = true)
    private Integer filmId;

    @Column(name = "film_name")
    private String filmName;

    @Column(name = "year")
    private Integer year;

    @Column(name = "rating")
    private Double rating;

    @Column(name = "description")
    private String description;
}
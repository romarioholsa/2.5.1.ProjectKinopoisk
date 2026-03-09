package org.kinopoiskapp;

// Этот класс нужен для:
/*
Определения точки входа приложения

Инициалициализации Spring Boot

Автоматического сканирования компонентов

Настройка бинов и конфигураций

Поднимает встроенный сервер
 */

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FilmServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(FilmServiceApplication.class, args);
    }

}

CREATE TABLE films (
                       id BIGSERIAL PRIMARY KEY,
                       film_id INT NOT NULL UNIQUE,
                       film_name VARCHAR(255),
                       year INT,
                       rating DOUBLE PRECISION,
                       description TEXT
);
CREATE SCHEMA IF NOT EXISTS work;

CREATE TABLE IF NOT EXISTS work.artist
(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(200) NOT NULL,
    birth_date DATE
);

CREATE TABLE IF NOT EXISTS work.picture
(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    year INT,
    author_id BIGINT NOT NULL,
    CONSTRAINT fk_picture_artist FOREIGN KEY (author_id)
        REFERENCES work.artist(id)
        ON DELETE RESTRICT
);
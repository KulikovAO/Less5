DROP TABLE IF EXISTS users;
CREATE TABLE users (id BIGSERIAL PRIMARY KEY, username VARCHAR(255) UNIQUE);
INSERT INTO users (username) VALUES('Maksimov');
INSERT INTO users (username) VALUES('Afanasev');
INSERT INTO users (username) VALUES('Krendelev');
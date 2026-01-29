CREATE TABLE IF NOT EXISTS users (
    id BIGINT PRIMARY KEY,
    age INTEGER,
    country VARCHAR(64),
    score INTEGER,
    is_active BOOLEAN
);

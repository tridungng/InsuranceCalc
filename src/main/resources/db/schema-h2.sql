CREATE TABLE IF NOT EXISTS regions (
    id BIGINT PRIMARY KEY,
    postcode VARCHAR(10) NOT NULL,
    state VARCHAR(100) NOT NULL,
    country VARCHAR(100) NOT NULL,
    city VARCHAR(100),
    district VARCHAR(100),
    test123 VARCHAR(100)
);
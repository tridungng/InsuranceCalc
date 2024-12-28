CREATE TABLE IF NOT EXISTS regions (
    postcode VARCHAR(10) PRIMARY KEY,
    state VARCHAR(100) NOT NULL,
    country VARCHAR(100) NOT NULL,
    city VARCHAR(100),
    district VARCHAR(100),
    region_factor DOUBLE NOT NULL
    );
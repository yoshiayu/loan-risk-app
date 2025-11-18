DROP TABLE IF EXISTS loans;
DROP TABLE IF EXISTS customers;

CREATE TABLE customers (
    id          SERIAL PRIMARY KEY,
    name        VARCHAR(100) NOT NULL,
    segment     VARCHAR(50),
    risk_score  INTEGER
);

CREATE TABLE loans (
    id            SERIAL PRIMARY KEY,
    customer_id   INTEGER NOT NULL REFERENCES customers(id),
    product       VARCHAR(100) NOT NULL,
    amount        NUMERIC(15,2) NOT NULL,
    status        VARCHAR(20) NOT NULL,
    risk_level    VARCHAR(20) NOT NULL,
    risk_comment  VARCHAR(500)
);

CREATE TABLE users (
                       id INTEGER PRIMARY KEY AUTOINCREMENT,
                       email VARCHAR(255) UNIQUE,
                       password VARCHAR(255),
                       pin VARCHAR(4),
                       balance DOUBLE
);

CREATE TABLE transactions (
                              id INTEGER PRIMARY KEY AUTOINCREMENT,
                              user_id INTEGER,
                              type VARCHAR(255),
                              amount DOUBLE,
                              createdAt DATETIME DEFAULT CURRENT_TIMESTAMP,
                              FOREIGN KEY(user_id) REFERENCES users (id)
);
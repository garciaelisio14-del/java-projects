-- Tabela usada pelos exemplos JDBC (base de dados "books").
CREATE TABLE IF NOT EXISTS authors (
    authorID  SERIAL PRIMARY KEY,
    firstName VARCHAR(30) NOT NULL,
    lastName  VARCHAR(30) NOT NULL
);

-- Dados de exemplo (fictícios)
INSERT INTO authors (firstName, lastName) VALUES
    ('Ana',    'Silva'),
    ('Bruno',  'Costa'),
    ('Carla',  'Mendes');

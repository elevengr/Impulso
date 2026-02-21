CREATE EXTENSION IF NOT EXISTS "pgcrypto";

DROP TABLE goal;

CREATE TABLE IF NOT EXISTS goal (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(255),
    description VARCHAR(255),
    difficulty INTEGER, -- Alterado para INTEGER para bater com o Java e corrigido o nome
    user_id UUID NOT NULL,
    CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);
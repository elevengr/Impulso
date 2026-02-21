CREATE EXTENSION IF NOT EXISTS "pgcrypto";

CREATE TABLE IF NOT EXISTS goal {
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(255),
    description VARCHAR(255),
    dificulty NUMERIC(),
    user_id UUID REFERENCES users(id) NOT NULL ON DELETE CASCADE,
}
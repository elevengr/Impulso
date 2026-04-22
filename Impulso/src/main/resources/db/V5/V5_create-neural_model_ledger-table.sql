CREATE EXTENSION IF NOT EXISTS "pgcrypto";

CREATE TABLE IF NOT EXISTS neural_model_ledger (
    id UUID PRIMARY KEY DEFAULT  gen_random_uuid(),
    version VARCHAR(20) NOT NULL,
    weights JSONB NOT NULL,
    biases JSONB NOT NULL,
    accuracy DECIMAL(5,4),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    is_active BOOLEAN DEFAULT false
)
ALTER TABLE knowledge.ingestion_runs
    ADD COLUMN queued_at TIMESTAMPTZ;

UPDATE knowledge.ingestion_runs
SET queued_at = started_at;

ALTER TABLE knowledge.ingestion_runs
    ALTER COLUMN queued_at SET NOT NULL,
    ALTER COLUMN started_at DROP NOT NULL;

COMMENT ON COLUMN knowledge.ingestion_runs.queued_at IS 'Server timestamp when the synchronization request was accepted into the queue.';


ALTER TABLE knowledge.ingestion_runs
    ADD COLUMN idempotency_key TEXT,
    ADD CONSTRAINT ingestion_runs_idempotency_key_uk UNIQUE (idempotency_key);

UPDATE knowledge.ingestion_runs
SET idempotency_key = id::TEXT;

ALTER TABLE knowledge.ingestion_runs
    ALTER COLUMN idempotency_key SET NOT NULL;

COMMENT ON COLUMN knowledge.ingestion_runs.idempotency_key IS 'Caller-supplied key that identifies one synchronization request; a repeated request with the same key does not create another run.';
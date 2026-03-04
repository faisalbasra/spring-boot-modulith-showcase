-- Definitive Spring Modulith 2.0.x schema for PostgreSQL
-- Matches JdbcEventPublicationRepositoryV2 requirements
CREATE TABLE IF NOT EXISTS event_publication
(
  id                  UUID NOT NULL,
  completion_date     TIMESTAMP WITH TIME ZONE,
  event_type          TEXT NOT NULL,
  listener_id         TEXT NOT NULL,
  publication_date    TIMESTAMP WITH TIME ZONE NOT NULL,
  serialized_event    TEXT NOT NULL,
  status              TEXT NOT NULL,
  completion_attempts INTEGER NOT NULL DEFAULT 0,
  PRIMARY KEY (id)
);
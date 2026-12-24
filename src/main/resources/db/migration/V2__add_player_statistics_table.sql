CREATE TABLE player_statistics
(
    id              UUID    PRIMARY KEY,
    victories_count INTEGER,
    losses_count    INTEGER,
    rating          INTEGER,
    mmr             INTEGER,
    created_at      TIMESTAMP WITH TIME ZONE,
    updated_at      TIMESTAMP WITH TIME ZONE
);

ALTER TABLE player
    ADD COLUMN player_statistics_id UUID;

ALTER TABLE player
    ADD CONSTRAINT fk_player_statistics FOREIGN KEY (player_statistics_id) REFERENCES player_statistics(id);
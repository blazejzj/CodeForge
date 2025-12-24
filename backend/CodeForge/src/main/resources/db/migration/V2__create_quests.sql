CREATE TYPE quest_difficulty AS ENUM ('EASY', 'MEDIUM', 'HARD');

CREATE TABLE quests (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    title VARCHAR(150) NOT NULL,
    description TEXT NOT NULL,
    difficulty quest_difficulty NOT NULL,
    constraints TEXT,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT chk_quest_title_not_blank CHECK (length(trim(title)) > 0)
);

CREATE TABLE daily_quests (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    quest_date DATE NOT NULL,
    difficulty quest_difficulty NOT NULL,
    quest_id UUID NOT NULL REFERENCES quests(id) ON DELETE CASCADE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),

    UNIQUE (quest_date, difficulty)
);

CREATE INDEX idx_daily_quests_date ON daily_quests (quest_date);
CREATE INDEX idx_daily_quests_quest_id ON daily_quests (quest_id);

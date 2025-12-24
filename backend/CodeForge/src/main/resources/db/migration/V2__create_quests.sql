CREATE TYPE quest_difficulty AS ENUM ('EASY', 'MEDIUM', 'HARD')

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
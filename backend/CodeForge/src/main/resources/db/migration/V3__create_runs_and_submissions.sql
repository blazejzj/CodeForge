CREATE TYPE submission_kind AS ENUM ('SOLUTION', 'DUEL');
CREATE TYPE submission_visibility AS ENUM ('PRIVATE', 'FRIENDS', 'PUBLIC');

CREATE TABLE submissions (
        id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
        user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
        quest_id UUID NOT NULL REFERENCES quests(id) ON DELETE CASCADE,
        kind submission_kind NOT NULL DEFAULT 'SOLUTION',
        daily_quest_id UUID NULL REFERENCES daily_quests(id) ON DELETE SET NULL,
        duel_id UUID NULL,
        language VARCHAR(30) NOT NULL DEFAULT 'JAVA',
        code TEXT NOT NULL,
        is_completed BOOLEAN NOT NULL DEFAULT FALSE,
        completed_at TIMESTAMPTZ,
        visibility submission_visibility NOT NULL DEFAULT 'PRIVATE',
        notes TEXT,
        created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
        updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),

        CONSTRAINT chk_completed_at
        CHECK (
            (is_completed = FALSE AND completed_at IS NULL)
             OR (is_completed = TRUE  AND completed_at IS NOT NULL)
        )
);

CREATE INDEX idx_submissions_user_created ON submissions (user_id, created_at DESC);
CREATE INDEX idx_submissions_quest_created ON submissions (quest_id, created_at DESC);
CREATE INDEX idx_submissions_daily ON submissions (daily_quest_id) WHERE daily_quest_id IS NOT NULL;
CREATE INDEX idx_submissions_created ON submissions (created_at DESC);

CREATE UNIQUE INDEX uniq_submissions_user_dailyquest_completed
    ON submissions (user_id, daily_quest_id)
    WHERE daily_quest_id IS NOT NULL AND is_completed = TRUE;
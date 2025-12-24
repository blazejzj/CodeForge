CREATE TYPE friend_request_status AS ENUM ('PENDING', 'ACCEPTED', 'DECLINED', 'CANCELED');

CREATE TABLE friend_requests (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    requester_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    addressee_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    status friend_request_status NOT NULL DEFAULT 'PENDING',
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    responded_at TIMESTAMPTZ,

    CONSTRAINT chk_not_self_request CHECK (requester_id <> addressee_id)
);

CREATE INDEX idx_friend_requests_addressee_status_created
    ON friend_requests (addressee_id, status, created_at DESC);

CREATE INDEX idx_friend_requests_requester_status_created
    ON friend_requests (requester_id, status, created_at DESC);

CREATE UNIQUE INDEX uniq_pending_friend_request_pair
    ON friend_requests (
                        LEAST(requester_id, addressee_id),
                        GREATEST(requester_id, addressee_id)
        )
    WHERE status = 'PENDING';

CREATE TABLE friendships (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id_a UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    user_id_b UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),

    CONSTRAINT chk_friendship_not_self CHECK (user_id_a <> user_id_b),
    CONSTRAINT chk_friendship_order CHECK (user_id_a < user_id_b)
);

CREATE UNIQUE INDEX uniq_friendship_pair
    ON friendships (user_id_a, user_id_b);

CREATE INDEX idx_friendships_a_created ON friendships (user_id_a, created_at DESC);
CREATE INDEX idx_friendships_b_created ON friendships (user_id_b, created_at DESC);
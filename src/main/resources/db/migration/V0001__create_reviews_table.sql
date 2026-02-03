-- Create reviews table
CREATE TABLE IF NOT EXISTS reviews (
    id UUID PRIMARY KEY,
    version BIGINT DEFAULT 0,
    author_id UUID NOT NULL,
    rating REAL NOT NULL,
    person_id UUID,
    comment TEXT,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE,
    CONSTRAINT chk_rating CHECK (rating >= 0 AND rating <= 5),
    CONSTRAINT uk_reviews_author_person UNIQUE (author_id, person_id)
);
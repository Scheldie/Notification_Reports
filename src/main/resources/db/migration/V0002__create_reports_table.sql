-- Create reports table
CREATE TABLE IF NOT EXISTS reports (
    id BIGSERIAL PRIMARY KEY,
    reporter_id UUID NOT NULL,
    moderator_id UUID,
    reason VARCHAR(100) NOT NULL,
    details TEXT,
    status VARCHAR(50) NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE,
    type VARCHAR(50) NOT NULL,
    target_id UUID NOT NULL,
    CONSTRAINT uk_reports_reporter_target_type UNIQUE (reporter_id, target_id, type)
);
CREATE TABLE IF NOT EXISTS guest_access_log (
    id BIGSERIAL PRIMARY KEY,
    full_name VARCHAR(120) NOT NULL,
    email VARCHAR(180),
    phone VARCHAR(30),
    document_id VARCHAR(30),
    mac_address VARCHAR(32) NOT NULL,
    ip_address VARCHAR(45),
    terms_version VARCHAR(20) NOT NULL,
    accepted_terms BOOLEAN NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
    );

CREATE INDEX IF NOT EXISTS idx_guest_access_log_mac ON guest_access_log(mac_address);
CREATE INDEX IF NOT EXISTS idx_guest_access_log_created_at ON guest_access_log(created_at);
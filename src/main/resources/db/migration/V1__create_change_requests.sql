CREATE TABLE change_request (
  id UUID PRIMARY KEY,
  title VARCHAR(200) NOT NULL,
  description TEXT NOT NULL,
  requester_email VARCHAR(255) NOT NULL,
  status VARCHAR(30) NOT NULL,
  priority VARCHAR(30) NOT NULL,
  created_at TIMESTAMPTZ NOT NULL,
  updated_at TIMESTAMPTZ NOT NULL
);

CREATE INDEX idx_change_request_status ON change_request(status);
CREATE INDEX idx_change_request_created_at ON change_request(created_at);

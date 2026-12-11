CREATE TABLE IF NOT EXISTS transfers (
  id BIGSERIAL PRIMARY KEY,
  sender VARCHAR(100) NOT NULL,
  receiver VARCHAR(100) NOT NULL,
  amount DECIMAL(19,2) NOT NULL,
  currency VARCHAR(10) NOT NULL DEFAULT 'USD',
  status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO transfers (sender, receiver, amount, currency, status) VALUES
('Danai', 'Tari', 150.00, 'USD', 'COMPLETED'),
('Tari', 'Danai', 50.00, 'USD', 'PENDING')
ON CONFLICT DO NOTHING;
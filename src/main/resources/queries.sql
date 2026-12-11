-- queries.sql

-- (a) PENDING transfers older than 1 hour, with customer and recipient names
SELECT
    t.id AS transfer_id,
    c.full_name AS customer_name,
    r.full_name AS recipient_name,
    t.amount,
    t.fee,
    t.total,
    t.from_currency,
    t.to_currency,
    t.status,
    t.created_at
FROM transfers t
JOIN customers c ON t.customer_id = c.id
JOIN recipients r ON t.recipient_id = r.id
WHERE t.status = 'PENDING'
  AND t.created_at < NOW() - INTERVAL '1 hour'
ORDER BY t.created_at;

-- (b) Total amount and total fees per customer for this month, highest first
SELECT
    c.full_name AS customer_name,
    COUNT(t.id) AS transfer_count,
    SUM(t.amount) AS total_amount,
    SUM(t.fee) AS total_fees
FROM customers c
JOIN transfers t ON t.customer_id = c.id
WHERE t.created_at >= DATE_TRUNC('month', CURRENT_DATE)
  AND t.created_at < DATE_TRUNC('month', CURRENT_DATE) + INTERVAL '1 month'
GROUP BY c.id, c.full_name
ORDER BY total_amount DESC;

-- (c) Customers who have never sent a transfer
SELECT
    c.id,
    c.full_name,
    c.email,
    c.country,
    c.created_at
FROM customers c
WHERE NOT EXISTS (
    SELECT 1
    FROM transfers t
    WHERE t.customer_id = c.id
)
ORDER BY c.full_name;
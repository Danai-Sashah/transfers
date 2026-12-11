-- sample data

INSERT INTO customers (id, full_name, email, phone, country, created_at) VALUES
(1, 'Danai Phiri', 'danai.phiri@gmail.com', '0773 123 456', 'Zimbabwe', '2025-01-08 09:12:34'),
(2, 'Tariro Moyo', 'tariro.moyo@yahoo.com', '0772 987 654', 'Zimbabwe', '2025-01-22 14:05:11'),
(3, 'Kudakwashe Dube', 'k.dube@gmail.com', '0781 555 019', 'South Africa', '2025-02-03 11:47:52')
ON CONFLICT (id) DO NOTHING;

INSERT INTO recipients (id, customer_id, full_name, account_number, bank_or_wallet, country, created_at) VALUES
(1, 1, 'Chipo Phiri', '10023456789', 'CBZ Bank', 'Zimbabwe', '2025-01-08 09:20:10'),
(2, 1, 'Tawanda Phiri', '0773123456', 'EcoCash', 'Zimbabwe', '2025-01-14 16:33:02'),
(3, 2, 'Rutendo Moyo', '630458921', 'FNB', 'South Africa', '2025-01-22 14:18:44'),
(4, 3, 'Farai Dube', '200456781', 'Capitec Bank', 'South Africa', '2025-02-03 12:01:19')
ON CONFLICT (id) DO NOTHING;

INSERT INTO transfers (id, customer_id, recipient_id, amount, fee, total, from_currency, to_currency, status, created_at) VALUES
(1, 1, 1, 85.50, 4.28, 89.78, 'USD', 'USD', 'PAID', '2025-01-09 10:02:15'),
(2, 1, 2, 120.00, 6.00, 126.00, 'USD', 'USD', 'PAID', '2025-01-16 13:44:09'),
(3, 1, 1, 47.99, 2.40, 50.39, 'USD', 'USD', 'PENDING', '2025-01-28 08:15:47'),
(4, 2, 3, 210.75, 10.54, 221.29, 'USD', 'ZAR', 'PAID', '2025-02-06 15:22:31'),
(5, 2, 3, 63.20, 3.16, 66.36, 'USD', 'ZAR', 'FAILED', '2025-02-14 09:51:03'),
(6, 2, 3, 180.00, 9.00, 189.00, 'USD', 'ZAR', 'PENDING', '2025-02-27 17:08:26'),
(7, 3, 4, 950.00, 47.50, 997.50, 'ZAR', 'ZAR', 'PAID', '2025-03-05 11:19:58'),
(8, 3, 4, 320.50, 16.03, 336.53, 'ZAR', 'ZAR', 'CANCELLED', '2025-03-18 19:02:41'),
(9, 1, 2, 275.00, 13.75, 288.75, 'USD', 'USD', 'PAID', '2025-04-01 10:37:12'),
(10, 3, 4, 1500.00, 75.00, 1575.00, 'ZAR', 'ZAR', 'PENDING', '2025-04-11 08:44:55')
ON CONFLICT (id) DO NOTHING;
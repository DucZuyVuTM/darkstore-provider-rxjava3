-- Deliveries
INSERT INTO deliveries (id, order_id, delivery_datetime, status) VALUES (1, 1, NOW() + INTERVAL '1 day', 'PENDING')
ON CONFLICT (id) DO NOTHING;

INSERT INTO deliveries (id, order_id, delivery_datetime, status) VALUES (2, 2, NOW() + INTERVAL '2 days', 'IN_TRANSIT')
ON CONFLICT (id) DO NOTHING;

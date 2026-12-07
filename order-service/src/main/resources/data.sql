-- Darkstores
INSERT INTO darkstore (id, address) VALUES (1, '191144, St. Petersburg, Moskovsky pr-t, 50')
ON CONFLICT (id) DO NOTHING;

INSERT INTO darkstore (id, address) VALUES (2, '109316, Moscow, Ryazansky pr-t, 55')
ON CONFLICT (id) DO NOTHING;

-- Goods
INSERT INTO good (id, name, price) VALUES (1, 'Milk 3.2%', 89.90)
ON CONFLICT (id) DO NOTHING;

INSERT INTO good (id, name, price) VALUES (2, 'Bread white', 45.50)
ON CONFLICT (id) DO NOTHING;

INSERT INTO good (id, name, price) VALUES (3, 'Eggs DO 10pcs', 120.00)
ON CONFLICT (id) DO NOTHING;

INSERT INTO good (id, name, price) VALUES (4, 'Sugar 1kg', 75.00)
ON CONFLICT (id) DO NOTHING;

INSERT INTO good (id, name, price) VALUES (5, 'Salt 1kg', 35.00)
ON CONFLICT (id) DO NOTHING;

-- Orders
INSERT INTO orders (id, darkstore_id, status, created_at) VALUES (1, 1, 'SUBMITTED', NOW() - INTERVAL '2 hours')
ON CONFLICT (id) DO NOTHING;

INSERT INTO orders (id, darkstore_id, status, created_at) VALUES (2, 1, 'ASSEMBLY', NOW() - INTERVAL '1 hour')
ON CONFLICT (id) DO NOTHING;

INSERT INTO orders (id, darkstore_id, status, created_at) VALUES (3, 2, 'DELIVERY', NOW() - INTERVAL '30 minutes')
ON CONFLICT (id) DO NOTHING;

-- Goods List
INSERT INTO goods_list (id, order_id, good_id, count) VALUES (1, 1, 1, 2)
ON CONFLICT (id) DO NOTHING;

INSERT INTO goods_list (id, order_id, good_id, count) VALUES (2, 1, 2, 1)
ON CONFLICT (id) DO NOTHING;

INSERT INTO goods_list (id, order_id, good_id, count) VALUES (3, 1, 3, 1)
ON CONFLICT (id) DO NOTHING;

INSERT INTO goods_list (id, order_id, good_id, count) VALUES (4, 2, 4, 2)
ON CONFLICT (id) DO NOTHING;

INSERT INTO goods_list (id, order_id, good_id, count) VALUES (5, 3, 5, 3)
ON CONFLICT (id) DO NOTHING;

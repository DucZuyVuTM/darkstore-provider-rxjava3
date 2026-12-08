-- Darkstores
INSERT INTO darkstores (id, address) VALUES (1, '191144, St. Petersburg, Moskovsky pr-t, 50')
ON CONFLICT (id) DO NOTHING;

INSERT INTO darkstores (id, address) VALUES (2, '109316, Moscow, Ryazansky pr-t, 55')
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

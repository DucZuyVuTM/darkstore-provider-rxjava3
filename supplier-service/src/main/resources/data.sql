-- Suppliers
INSERT INTO suppliers (id, name, address) VALUES (1, 'Fruit Supplier Co.', '123 Orchard Street')
ON CONFLICT (id) DO NOTHING;

INSERT INTO suppliers (id, name, address) VALUES (2, 'Electronics Provider Ltd.', '456 Tech Avenue')
ON CONFLICT (id) DO NOTHING;

-- Goods
INSERT INTO goods (id, name, stock_quantity, price, supplier_id) VALUES (1, 'Apple', 100, 1.50, 1)
ON CONFLICT (id) DO NOTHING;

INSERT INTO goods (id, name, stock_quantity, price, supplier_id) VALUES (2, 'Banana', 200, 0.80, 1)
ON CONFLICT (id) DO NOTHING;

INSERT INTO goods (id, name, stock_quantity, price, supplier_id) VALUES (3, 'Laptop', 50, 999.99, 2)
ON CONFLICT (id) DO NOTHING;

INSERT INTO goods (id, name, stock_quantity, price, supplier_id) VALUES (4, 'Headphones', 150, 49.99, 2)
ON CONFLICT (id) DO NOTHING;

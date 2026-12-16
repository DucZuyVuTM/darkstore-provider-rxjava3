-- Default Admin User
INSERT INTO users (id, username, password, role) VALUES (1, 'admin', '$2a$10$N.ZOnaGmRgOeGdF2nZU0Wen7NkO8Qj4hGq9X5JZ3Y2K4L6M8O0P2Q', 'ADMIN')
ON CONFLICT (id) DO NOTHING;

-- Default User
INSERT INTO users (id, username, password, role) VALUES (2, 'user', '$2a$10$N.ZOnaGmRgOeGdF2nZU0Wen7NkO8Qj4hGq9X5JZ3Y2K4L6M8O0P2Q', 'USER')
ON CONFLICT (id) DO NOTHING;
